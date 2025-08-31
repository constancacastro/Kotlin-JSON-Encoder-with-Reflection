package pt.isel

import kotlin.reflect.KCallable
import kotlin.reflect.KProperty1
import kotlin.reflect.full.createInstance
import kotlin.reflect.full.findAnnotation
import kotlin.reflect.full.memberProperties
import kotlin.reflect.full.functions
import kotlin.reflect.jvm.isAccessible
import kotlin.reflect.jvm.javaType

fun Any.membersToJson(): String {

    val json = mutableListOf<String>()
    //properties
    this::class.memberProperties.forEach { property ->
        property.isAccessible = true

        try {
            val propertyName = property.findAnnotation<ToJsonPropName>()?.name ?: property.name
            val value = when (property) {
                is KProperty1<*, *> -> {
                    @Suppress("UNCHECKED_CAST")
                    val accessor = property as KProperty1<Any, *>
                    accessor.get(this)
                }
                else -> null
            }
            val jsonValue = getJsonValue(property, value)
            json.add("\"$propertyName\":$jsonValue")

        } catch (e: Exception) {
            print(e.message)
        }
    }
    //paramterless functions
    this::class.functions
        .filter {
            it.parameters.size == 1 &&
                    //it.returnType.javaType != Void.TYPE &&
                    it.returnType.javaType != Unit::class.java
        }
        .forEach { function ->
            function.isAccessible = true

            try {
                val value = function.call(this)
                val functionName = function.findAnnotation<ToJsonPropName>()?.name ?: function.name
                val jsonValue = getJsonValue(function, value)

                json.add("\"$functionName\":$jsonValue")
            } catch (e: Exception) {
                print(e.message)
            }
        }

    return "{${json.joinToString(",")}}"
}

private fun getJsonValue(member: KCallable<*>, value: Any?): String {
    if (value == null) return "null"

    val formAnnot = member.findAnnotation<ToJsonFormatter>()
    if (formAnnot != null) {
        try {
            val formatter = formAnnot.formatter.createInstance()
            return formatter.format(value)
        } catch (e: Exception) {
            print(e.message)
        }
    }

    return when (value) {
        is String -> "\"$value\""
        is Number -> value.toString()
        is Boolean -> value.toString()
        is Array<*> -> arrayToJson(value)
        is Collection<*> -> collectionToJson(value)
        is Map<*, *> -> mapToJson(value)
        else -> value.membersToJson()
    }
}

private fun arrayToJson(array: Array<*>): String {
    val elements = array.mapNotNull { element ->
        element?.let { valueToJsonString(it) }
    }
    return "[${elements.joinToString(",")}]"
}

private fun collectionToJson(collection: Collection<*>): String {
    val elements = collection.mapNotNull { element ->
        element?.let { valueToJsonString(it) }
    }
    return "[${elements.joinToString(",")}]"
}

private fun mapToJson(map: Map<*, *>): String {
    val entries = map.entries
        .filter { it.key != null }
        .map { entry ->
            val keyString = when (val key = entry.key) {
                is String -> key
                else -> key.toString()
            }
            val valStr = entry.value?.let { valueToJsonString(it) } ?: "null"
            "\"$keyString\":$valStr"
        }
    return "{${entries.joinToString(",")}}"
}

private fun valueToJsonString(value: Any): String {
    return when (value) {
        is String -> "\"$value\""
        is Number -> value.toString()
        is Boolean -> value.toString()
        else -> value.membersToJson()
    }
}
