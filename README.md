# Kotlin JSON Encoder with Reflection

This project serves as a template for implementing a **JSON Encoder** in Kotlin, 
leveraging both **Java Reflection** and **Kotlin Reflection API**.

It is designed as an academic exercise to deepen understanding of reflection, 
as highlighted in Kristen Nygaard's quote:

> "Programming is understanding."

---

## 🚀 Features

- **fieldsToJson**  
  - Implemented in `FieldsToJson.kt`.  
  - Uses **Java Reflection API**.  
  - Converts declared fields of an object into JSON.  
  - Recursively processes non-primitive types.  
  - Must pass the provided tests:
    - `testAddressFieldsToJson()`
    - `testClassroomFieldsToJson()`

- **membersToJson**  
  - Implemented in `MembersToJson.kt`.  
  - Uses **Kotlin Reflection API**.  
  - Encodes:
    - Properties
    - Non-void, parameterless functions  
  - Recursive by design.  
  - Supports annotations:
    - `@ToJsonPropName` → rename JSON property.  
    - `@ToJsonFormatter` → apply a custom formatter `(Any) -> String`.  
  - Must pass the provided tests:
    - `testClassroomMembersToJson()`
    - `testPersonMembersToJson()`



