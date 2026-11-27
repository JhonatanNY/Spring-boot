# Spring Boot CRUD - API REST con Spring Security y JWT

API REST desarrollada con Java y Spring Boot para administrar productos y usuarios. El proyecto implementa operaciones CRUD, validaciones personalizadas y un sistema de autenticación y autorización mediante Spring Security y JSON Web Token (JWT).

## Tecnologías utilizadas

- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- Jakarta Bean Validation
- JWT (JSON Web Token)
- BCrypt
- Maven
- Base de datos relacional

## Funcionalidades

### Productos

- Listar productos.
- Consultar un producto por ID.
- Registrar productos.
- Actualizar productos mediante PUT.
- Actualizar parcialmente productos mediante PATCH.
- Eliminar productos.
- Validar campos obligatorios, precios y SKU único.

### Usuarios y seguridad

- Registro de usuarios.
- Validación de username único.
- Codificación de contraseñas mediante BCrypt.
- Autenticación mediante username y password.
- Generación de JWT después de iniciar sesión.
- Validación de tokens en solicitudes protegidas.
- Administración de roles y permisos.
- Autorización de endpoints según el rol del usuario.

## Seguridad

El proyecto utiliza Spring Security para controlar el acceso a los endpoints.

Los roles implementados son:

- `ROLE_USER`: usuario regular.
- `ROLE_ADMIN`: administrador.

La autenticación se realiza mediante JWT. Después de iniciar sesión correctamente, el cliente recibe un token que debe enviar en las solicitudes protegidas utilizando la cabecera:

`Authorization: Bearer <token>`

Las contraseñas se almacenan utilizando BCrypt, evitando guardar las contraseñas originales en la base de datos.


Los endpoints de productos requieren autenticación y autorización según las reglas configuradas en Spring Security.


## Objetivo del proyecto

Proyecto desarrollado con fines de aprendizaje para practicar el desarrollo de APIs REST con Spring Boot, la persistencia de datos mediante JPA, la validación de información y la implementación de autenticación y autorización con Spring Security y JWT.
