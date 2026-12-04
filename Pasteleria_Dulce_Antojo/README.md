# Dulce Antojo - Caso práctico 2

Proyecto base Spring Boot para Java 21, MySQL, Thymeleaf y Bootstrap.

## Requisitos
- JDK 21
- MySQL Server y MySQL Workbench
- Visual Studio Code con Extension Pack for Java y Spring Boot Extension Pack
- Maven (se incluye Maven Wrapper si se genera desde Spring Initializr; este ZIP usa `mvn` instalado)

## Configuración
1. En MySQL Workbench abre y ejecuta `database/pasteleria_ventas.sql`.
2. Abre esta carpeta en VS Code.
3. Verifica que `application.properties` tenga las credenciales indicadas por el caso.
4. En la terminal ejecuta `mvn spring-boot:run`.
5. Abre http://localhost:8087

## Usuarios de prueba
- admin / Admin123*
- cliente / Cliente123*

Si el hash incluido en el script no permite autenticar por diferencias del material de clase, genera el hash BCrypt para cada contraseña y actualiza `usuario.password`.

## Nota importante
Este entregable es una base funcional de trabajo, no una certificación de que todos los requisitos de la rúbrica estén completos. Antes de entregar, compila y prueba las rutas. El registro/activación por correo y el CRUD administrativo de usuarios requieren implementación adicional; las vistas de edición y confirmación modal se pueden ampliar.
