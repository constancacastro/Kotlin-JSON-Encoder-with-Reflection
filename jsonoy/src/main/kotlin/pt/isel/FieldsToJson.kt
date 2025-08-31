package pt.isel

import java.lang.reflect.Field
import java.lang.reflect.Modifier
import kotlin.reflect.full.createInstance

fun Any.fieldsToJson(): String {

    val fields = this.javaClass.declaredFields
        .filter { !Modifier.isStatic(it.modifiers) }
        .map { field -> field.isAccessible = true

            val fieldValue = field.get(this)
            if (fieldValue != null) {

                val fieldName = field.getAnnotation(ToJsonPropName::class.java)?.name ?: field.name
                val getValue = getFieldValue(field, fieldValue)

                "\"$fieldName\":$getValue"

            } else {

                val f = field.getAnnotation(ToJsonPropName::class.java)?.name ?: field.name
                "\"$f\":null"
            }
        }

    return "{${fields.joinToString(",")}}"
}

private fun getFieldValue(field: Field, value: Any): String {

    val formAnnot = field.getAnnotation(ToJsonFormatter::class.java)

    if (formAnnot != null) {

        val formatterClass = formAnnot.formatter
        val formatter = formatterClass.createInstance()
        return formatter.format(value)
    }

    return when (value) {

        is String -> "\"$value\""

        is Number -> value.toString()

        is Boolean -> value.toString()

        is Array<*> -> {
            val elem = value.mapNotNull {
                it?.let { elem ->
                    when (elem) {
                        is String -> "\"$elem\""

                        is Number -> elem.toString()

                        is Boolean -> elem.toString()

                        else -> elem.fieldsToJson()
                    }
                }
            }
            "[${elem.joinToString(",")}]"
        }

        is Collection<*> -> {
            val elements = value.mapNotNull {
                it?.let { elem ->
                    when (elem) {
                        is String -> "\"$elem\""
                        is Number -> elem.toString()
                        is Boolean -> elem.toString()
                        else -> elem.fieldsToJson()
                    }
                }
            }
            "[${elements.joinToString(",")}]"
        }

        is Map<*, *> -> {
            val entries = value.entries
                .filter { it.key != null }
                .map { entry -> entry.key.let{ key ->
                    val keyString = if (key is String) key else key.toString()
                    val valueString = entry.value?.let { v ->
                        when (v) {
                            is String -> "\"$v\""
                            is Number -> v.toString()
                            is Boolean -> v.toString()
                            else -> v.fieldsToJson()
                        }
                    } ?: "null"
                    "\"$keyString\":$valueString"
                }
                }
            "{${entries.joinToString(",")}}"
        }
        else -> value.fieldsToJson()
    }
}
