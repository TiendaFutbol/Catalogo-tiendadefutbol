# ms-catalogo (versión sencilla)

Java 17, Spring Boot 3.5.8, Oracle, JWT, Swagger. Puerto 8082.
Ejecutar el SQL de catálogo del informe y abrir esta carpeta (la que contiene pom.xml) en VS Code. Ejecutar MsCatalogoApplication.java o `mvn spring-boot:run`.
Swagger: http://localhost:8082/swagger-ui.html

La configuración local usa C##ms_catalogo. application-local.yml es local y está ignorado por Git. No publicar secretos; para otro ambiente usar JWT_SECRET, DB_PASSWORD y CLAVE_INTERNA.
En application-local.yml también va `app.clave-interna`, que debe ser igual a la de ms-ventas.

CRUD: /api/regiones, /api/comunas, /api/categorias, /api/colecciones, /api/productos, /api/ofertas. GET público; POST, PUT y DELETE requieren token admin de identidad. Las rutas adicionales anteriores se conservan. Los datos JSON de éxito se mantienen.

Ejemplo: POST /api/categorias con Bearer token admin y body {"nombre":"Prueba catálogo"}; luego GET, PUT y DELETE usando el ID que devolvió el POST. Verificar 201, 200, 200, 204. Sin token, POST debe dar 401; con token cliente, 403.

No se incluye target ni Node. target aparecerá automáticamente al compilar. Las pruebas unitarias están en src/test y se ejecutan con `mvn test`; las pruebas Vitest se realizan en React y las de integración se documentan en Postman.

## Descuento de stock

`POST /api/productos/descontar-stock` lo usa solo ms-ventas al pagar una orden. No usa token: exige la cabecera
`X-Clave-Interna` con el valor de `app.clave-interna`. Descuenta todos los productos o ninguno; si falta stock responde 409.


## Subida de imágenes de productos

El endpoint `POST /api/productos/imagenes` recibe un archivo en formato `multipart/form-data`.
El campo del archivo debe llamarse `archivo`. Requiere token de administrador.

Formatos permitidos: JPG, PNG y WEBP. Tamaño máximo: 5 MB.
La respuesta contiene la propiedad `url`. Esa URL se guarda en el campo `img` al crear o actualizar el producto.

Las imágenes se guardan por defecto en `uploads/productos` y se sirven desde `/uploads/productos/`.
Para cambiar la carpeta se puede configurar la variable `UPLOAD_DIR`.

Importante: esta solución guarda archivos en el disco local del servidor. En despliegues donde el disco sea temporal o existan varias instancias, se debe configurar almacenamiento persistente o un servicio de archivos externo.
