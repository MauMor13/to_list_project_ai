# 🚀 Desafío Práctico: API REST de Tareas (To-Do List) con Asistencia de IA

## 1. 📝 Descripción del Proyecto

Este proyecto es una **API REST minimalista** para la gestión de una lista de tareas (To-Do List), construida con *
*Spring Boot** y **Java**.

El objetivo principal es cumplir con los requisitos básicos de un CRUD sobre la entidad `Tarea`, manteniendo los datos *
*en memoria** para simplificar la configuración.

El desarrollo de esta API se realizó utilizando activamente un Asistente de IA (GitHub Copilot) para asistir en la
generación de *boilerplate*, refactorización, documentación y búsqueda de *bugs*, aplicando los principios de *Prompt
Engineering*.

---

## 2. 🛠️ Configuración y Ejecución

### Prerrequisitos

* **Java Development Kit (JDK) 17 o superior.**
* **Gradle** (usado para la gestión del proyecto).
* **Postman/cURL/Thunder Client** para probar los *endpoints*.

### Estructura del Proyecto

El proyecto sigue una arquitectura MVC básica de Spring Boot, utilizando el patrón **Repository** para abstraer la capa
de datos. La implementación inicial usa colecciones de Java seguras para hilos.

### 🏃 Ejecución del Proyecto

1. **Clonar el repositorio:**
   ```bash
   git clone 
   cd to_do_list_ia
   ```
2. **Ejecutar la aplicación (usando Gradle Wrapper):**
   ```powershell
   ./gradlew bootRun
   ```
3. La API estará disponible en: `http://localhost:8080`

---

## 3. ⚙️ Endpoints de la API (CRUD Básico)

Todos los *endpoints* utilizan la ruta base `/api/tasks`.

| Método HTTP | Endpoint | Descripción | Cuerpo de la Solicitud (Ej.) | Código de Estado |
| :--- | :--- | :--- | :--- | :--- |
| **GET** | `/api/tasks` | Obtiene todas las tareas. | N/A | 200 OK |
| **GET** | `/api/tasks/{id}` | Obtiene una tarea específica. | N/A | 200 OK / 404 Not Found |
| **POST** | `/api/tasks` | Crea una nueva tarea. | `{ "title": "Nueva tarea", "description": "Detalles." }` | 201 Created |
| **PUT** | `/api/tasks/{id}` | Actualiza completamente una tarea. | `{ "title": "Actualizado", "description": "Nuevo detalle", "completed": true }` | 200 OK / 404 Not Found |
| **DELETE** | `/api/tasks/{id}` | Elimina una tarea por su ID. | N/A | 204 No Content / 404 Not Found |

---

## 4. 🧠 Proceso de Interacción con la IA

Se utilizó **GitHub Copilot** como asistente principal para el desarrollo.

### 4.1 Herramientas y Modelos Utilizados

| Herramienta | Modelo de IA       |
| :--- |:-------------------|
| **Asistente de IA** | **GitHub Copilot** |
| **Modelo** | **GPT-5 mini**     |

### 4.2 Ejemplos de Prompts Efectivos (Mínimo 3)

| Tipo de Tarea | Prompt Utilizado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | Análisis (Aplicación de Tarea, Contexto, Rol y Formato)                                                                                                      |
| :--- |:---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|:-------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **Generación de Boilerplate y Estructura** | Necesito la estructura de carpeta para una API REST básica que gestione una lista de "Tareas" (To-Do list) que tenga solo la entidad tareas y  algunos enpoint que retorner o modifiquen los datos los cuales seran almacenados de forma local                                                                                                                                                                                                                                                                                                                                                                                                                 | La tarea define el resultado esperado (estructura de carpetas) y el alcance (gestionar una To-Do list), lo que permite a la IA enfocarse en la arquitectura. |
| **Refactorización y Documentación** | Actúa como un documentador técnico profesional de Java. Analiza el método de controlador Spring Boot que tengo seleccionado (`createTask`). Genera los comentarios Javadoc completos para este método, incluyendo:1.  Una descripción concisa del endpoint (Ej: "Crea una nueva tarea").2.  La etiqueta `@param` para el parámetro de la ruta (`@PathVariable`) y el cuerpo de la solicitud (`@RequestBody`).3.  La etiqueta `@return` que describa el objeto devuelto (`ResponseEntity<Task>`) y el código de estado HTTP (Ej: 201 Created).Devuelve solamente el bloque de comentarios Javadoc y la firma del método, sin el cuerpo de la función.           | La tarea es específica y estructurada, guiando a la IA a producir un entregable que cumple con el estándar de documentación Java para un controlador REST.   |
| **Búsqueda de Bugs y Manejo de Errores** | dime los posibles bugs y  si el manejo de errores puede mejorar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                | La consulta es simple y el contexto ya esta insertado automaticamente y aunque la pregunta no es detalada la respuesta fue muy buena.                        |

### 4.3 Reflexión sobre la Utilidad de la IA

 Me ayudó enormemente a generar la estructura inicial del Proyecto. También fue útil para sugerir mejoras en la gestión de errores y en la documentación del código como en darme muchas ideas de mejora para ampliar las funcionalidades.

### 4.4 Manejo de "Alucinaciones"

La IA creo codigo con lineas desorganizadas pero estaba completo, corregí manualmente el código reorganizandolo y validando su funcionalidad. Ademas de saltear el uso de la libreria Lombok la cual sintetiza mucho código repetitivo en Java, por lo que decidí agregarla manualmente al proyecto.

---

## 5. ⭐ Conclusiones Personales

Es una gran herramienta para acelerar el desarrollo, pero es crucial revisar y validar las sugerencias de la IA para asegurar la calidad del código e integridad del proyecto. Es importante detallar la consulta para obtener mejores resultados y evitar ambigüedades.