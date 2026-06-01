# Todo API - Gestor de Tareas Backend

Este es un proyecto backend desarrollado con **Java** y **Spring Boot** que implementa una API REST completa para la gestión de tareas (Todos). El proyecto está diseñado siguiendo las mejores prácticas de desarrollo, incluyendo la separación de responsabilidades, validación de datos y manejo global de excepciones.

## 🚀 Tecnologías Utilizadas

*   Java 21
*   **Spring Data JPA** (Persistencia de datos)
*   **PostgreSQL** 
*   **Jakarta Validation** (Validación de datos en request bodies)
*   **Maven** (Gestión de dependencias)

## 🏗️ Arquitectura y Características Técnicas

*   **Patrón Arquitectónico:** Implementación de arquitectura en capas (Controller, Service, Repository, Entity).
*   **Data Transfer Objects (DTOs):** Uso de DTOs para desacoplar las entidades de la base de datos de la capa de presentación, asegurando una transferencia de datos limpia y segura.
*   **Manejo Global de Excepciones:** Implementación de un `GlobalExceptionHandler` utilizando `@ControllerAdvice` para capturar errores del sistema o de validación, y retornar respuestas estructuradas y claras al cliente (formato JSON).
*   **Validación de Datos:** Uso de anotaciones de Jakarta (`@NotBlank`, `@Size`, etc.) para asegurar la integridad de los datos entrantes en los controladores.

## 🛠️ Endpoints Principales de la API

| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| **GET** | `/api/todos` | Obtiene la lista de todas las tareas. |
| **GET** | `/api/todos/{id}` | Obtiene los detalles de una tarea específica por su ID. |
| **POST** | `/api/todos` | Crea una nueva tarea (Requiere validación de cuerpo). |
| **PUT** | `/api/todos/{id}` | Actualiza una tarea existente. |
| **DELETE** | `/api/todos/{id}` | Elimina una tarea del sistema. |

## ⚙️ Requisitos e Instalación

** *"Nota: Recuerda cambiar el usuario y la contraseña en application.properties por las
 credenciales de tu propio servidor local de PostgreSQL antes de correr la aplicación."*

1. Clonar el repositorio:
```bash
   git clone [https://github.com/Nestor5697/tu-repositorio.git](https://github.com/Nestor5697/tu-repositorio.git)

