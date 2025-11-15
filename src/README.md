# Sistema de Gestión de Tareas 
Trabajo Práctico – Fundamentos de Spring Boot

## Descripción
Este proyecto implementa un sistema básico de gestión de tareas utilizando **Spring Boot**.  
El objetivo es aplicar:

- Beans
- ApplicationContext
- Inyección de dependencias
- Estereotipos (`@Service`, `@Repository`)
- Profiles (`dev` y `prod`)
- Configuración con `.properties`
- Autoconfiguración
- Ejecución de lógica mediante `CommandLineRunner`

---

## Tecnologías utilizadas
- Java 17
- Spring Boot 3.x
- Gradle
- Spring Boot DevTools
- Profiles y configuración externa

---

## Estructura del proyecto
src/main/java/org/example/
├── TareasApplication.java
├── model/
│ ├── Tarea.java
│ └── Prioridad.java
├── repository/
│ └── TareaRepository.java
└── service/
├── MensajeService.java
├── MensajeDevService.java
├── MensajeProdService.java
└── TareaService.java

src/main/resources/
├── application.properties
├── application-dev.properties
└── application-prod.properties
