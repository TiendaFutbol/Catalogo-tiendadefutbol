# ms-catalogo

Microservicio de catálogo de la tienda TikiTaka. Maneja productos, categorías, colecciones, ofertas, regiones, comunas e imágenes de productos.

## Tecnologías

- Java 17
- Spring Boot 3.5.8
- Spring Data JPA
- Spring Security con JWT
- Oracle
- Swagger (springdoc)

## Cómo ejecutar

1. Tener Oracle corriendo y el usuario `C##ms_catalogo` creado.
2. Abrir la carpeta en VS Code o IntelliJ.
3. Ejecutar `MsCatalogoApplication.java` o usar:

```
mvn spring-boot:run
```

El servicio queda en el puerto **8082**.

## Documentación

Swagger: http://localhost:8082/swagger-ui.html
