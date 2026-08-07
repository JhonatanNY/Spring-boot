# Spring Boot CRUD - Products API

Proyecto desarrollado como parte de mi aprendizaje de **Spring Boot**.

La aplicación consiste en una API REST para la gestión de productos, implementando operaciones CRUD y validaciones de datos.

## 🚀 Tecnologías utilizadas

* Java
* Spring Boot
* Spring Web
* Spring Data JPA
* Bean Validation
* MySQL
* Maven
* Postman

## 📌 Funcionalidades

Actualmente el proyecto cuenta con:

* Crear productos
* Listar todos los productos
* Obtener un producto por ID
* Actualizar productos
* Eliminar productos
* Validación de datos recibidos mediante `@Valid`
* Manejo de errores mediante `BindingResult`
* Mensajes de validación personalizados
* Validaciones mediante anotaciones como:

  * `@NotEmpty`
  * `@NotBlank`
  * `@NotNull`
  * `@Size`
  * `@Min`
* Implementación de un validador personalizado utilizando `Validator` y `ValidationUtils`
* Manejo de respuestas HTTP (`200`, `201`, `400`, `404`, etc.)


## ✅ Validaciones

Los productos cuentan con diferentes reglas de validación. Por ejemplo:

* El nombre es obligatorio.
* El nombre debe tener entre 3 y 20 caracteres.
* El precio no puede ser nulo.
* El precio debe ser mayor o igual a 500.
* La descripción es obligatoria.

Además de las validaciones mediante anotaciones, se implementó un **validador personalizado** con Spring para trabajar reglas adicionales.

## 🎯 Objetivo del proyecto

El objetivo principal es poner en práctica los conceptos aprendidos en Spring Boot y desarrollar progresivamente una API REST utilizando buenas prácticas y diferentes características del ecosistema Spring.


