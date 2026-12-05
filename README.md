# Granja La Esperanza — Backend de Gestión de Maquinaria, Inventario y Préstamos

API REST desarrollada como proyecto de grado para digitalizar y controlar las operaciones de maquinaria agrícola, mantenimiento preventivo, inventario y préstamos de herramientas en la granja **La Esperanza** de la Universidad de Cundinamarca.

---

## Funcionalidades Principales

* **Control operativo de maquinaria:** Registro de equipos agrícolas, historial de uso y seguimiento acumulado de horas de operación.
* **Mantenimiento preventivo:** Generación de alertas automáticas basadas en umbrales de horas de uso y programación de mantenimientos.
* **Gestión de préstamos:** Trazabilidad completa de entregas, devoluciones y estado de herramientas menores solicitadas por estudiantes y personal.
* **Inventario y reportes:** Control de existencias en almacén y consolidación de indicadores operativos.
* **Seguridad y control de acceso:** Autenticación y autorización basada en roles mediante Spring Security.

---

## Arquitectura y Diseño

El proyecto está construido como un monolito modular bajo una **arquitectura por capas** para mantener una separación clara entre la exposición de endpoints, la lógica de negocio y la persistencia:

* `src/main/java/...`
  * `controller/` — Endpoints REST y validación de peticiones HTTP
  * `service/` — Reglas de negocio, cálculos de horas y alertas
  * `repository/` — Acceso a datos con Spring Data JPA
  * `model/` — Entidades del dominio y relaciones
  * `dto/` — Objetos de transferencia de datos y mappers
  * `security/` — Configuración de Spring Security, filtros y roles

---

## Stack Tecnológico

* **Lenguaje y Framework:** Java 17+, Spring Boot, Spring Data JPA, Spring Security
* **Gestor de dependencias:** Maven (`mvnw`)
* **Base de datos:** PostgreSQL (alojada en Supabase)
* **Calidad y Pruebas:** JUnit 5, Mockito, Postman
* **Control de versiones:** Git, GitHub

---

## Mi Rol y Responsabilidades

* **Desarrollo backend integral:** Diseño e implementación de la API REST, modelos de dominio, mappers y lógica de negocio.
* **Modelado de base de datos:** Estructura relacional en PostgreSQL para maquinaria, historial de horas, mantenimientos, inventario y préstamos.
* **Seguridad:** Implementación de políticas de autenticación y permisos por rol con Spring Security.
* **Pruebas:** Desarrollo de pruebas unitarias para la lógica de negocio y validación de endpoints mediante colecciones en Postman.

---

## Ejecución Local

1. Clona el repositorio:
   ```bash
   git clone [https://github.com/alphacoding20/Granja-Esperanza-Backend.git](https://github.com/alphacoding20/Granja-Esperanza-Backend.git)
   cd Granja-Esperanza-Backend
   ```
2. Configura las variables de entorno necesarias para la conexión a PostgreSQL y la seguridad de la aplicación en `application.properties` o variables del sistema.
3. Ejecuta el proyecto utilizando el wrapper de Maven incluido en el repositorio:
   ```bash
   ./mvnw spring-boot:run
   ```
