# API REST - Sistema de Gestión de Clínica Veterinaria

## Descripción
Backend desarrollado en **Java y Spring Boot** diseñado para gestionar los expedientes de mascotas y la información de contacto de sus propietarios. Este proyecto destaca por la implementación robusta de relaciones en bases de datos relacionales y el manejo seguro de transferencia de datos para evitar desbordamientos de memoria en el servidor.

## Tecnologías Utilizadas
* **Lenguaje:** Java 21+
* **Framework:** Spring Boot 4
* **Base de Datos:** PostgreSQL
* **ORM:** Spring Data JPA / Hibernate
* **Documentación:** Swagger (Springdoc OpenAPI)
* **Otros:** Lombok, Jakarta Validation

## Arquitectura y Soluciones Técnicas
* **Relaciones Bidireccionales JPA:** Implementación de relaciones `@OneToMany` y `@ManyToOne` con estrategias `FetchType.LAZY` para optimizar las consultas a la base de datos.
* **Integridad Referencial:** Uso de `CascadeType.ALL` y protección contra registros huérfanos para mantener la base de datos limpia.
* **Prevención de Recursividad Infinita:** Aislamiento estricto de las entidades mediante el **Patrón DTO**. Los datos de salida se aplanan utilizando la **API de Streams** de Java para entregar un JSON limpio al cliente.
* **Query Methods (Filtros Avanzados):** Creación de búsquedas multicriterio delegando la lógica de filtrado directamente al motor de PostgreSQL.
* **Validaciones I/O:** Restricciones estrictas en los DTOs de entrada para garantizar la calidad de los datos antes de interactuar con la capa de persistencia.

## Instalación y Despliegue local

1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com/jonathanAguirre1999/vetapp.git
   ```
2. **Configuracion del entorno:**
   * **Dirígete a src/main/resources/**
   * **Renombra o haz una copia de application.properties.example a application.properties**
   * **Configura tus credenciales de PostgreSQL**
   ```bash
   spring.datasource.url=jdbc:postgresql://localhost:5432/clinica_veterinaria
   spring.datasource.username=TU_USUARIO
   spring.datasource.password=TU_CONTRASEÑA
   ```
3. **Ejecutar:**
    
    Inicia la aplicación desde tu IDE ejecutando la clase principal VetappApplication.java. Hibernate se encargará de crear y actualizar las tablas automáticamente (ddl-auto=update).

## Documentación y Testing ##
La API cuenta con documentación interactiva generada dinámicamente. Con el servidor en ejecución, visita: **http://localhost:8080/swagger-ui/index.html**

**Nota para desarrolladores:** En la carpeta **/postman** encontrarás una colección de Postman pre-configurada. Solo impórtala para tener acceso instantáneo a todos los endpoints probados y documentados.

