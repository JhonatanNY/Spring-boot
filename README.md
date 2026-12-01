# 🚀 REST API de Gestión de Productos y Usuarios con Spring Boot, JWT y AWS

API RESTful desarrollada con **Java 17** y **Spring Boot**, enfocada en la gestión de catálogo de productos y administración de usuarios con autenticación y autorización basada en **JSON Web Tokens (JWT)** y control de roles (`ROLE_ADMIN`, `ROLE_USER`). 

El proyecto fue desplegado en una arquitectura cloud sobre **Amazon Web Services (AWS)** utilizando **EC2 (Amazon Linux 2023)** para el servidor de aplicaciones y **Amazon RDS (MySQL)** para la persistencia de datos.

---

## 🛠️ Stack Tecnológico

* **Lenguaje:** Java 17 (OpenJDK / Amazon Corretto)
* **Framework Backend:** Spring Boot 3.x / 4.x
* **Seguridad:** Spring Security, JJWT (`io.jsonwebtoken`), BCryptPasswordEncoder, CORS Configuration
* **Persistencia & ORM:** Spring Data JPA, Hibernate
* **Base de Datos:** MySQL 8.4 (Local y Amazon RDS)
* **Validación:** Jakarta Bean Validation + Validaciones personalizadas (`@IsExistsDb`, `@ExistsByUsername`, `@IsRequired`) y Validation Groups (`Create`, `Update`)
* **Cloud & Despliegue:** AWS EC2 (Amazon Linux 2023), AWS RDS, SSH / SCP
* **Pruebas de API:** Postman

---

## 🏗️ Arquitectura del Proyecto

El código sigue una arquitectura en capas desacoplada y mantenible:

```text
src/main/java/com/example/app/springboot_crud
├── controllers/      # Endpoints REST (ProductController, UserController)
├── dto/              # Objetos de transferencia de datos para actualizaciones parciales (ProductPatchDto)
├── entities/         # Entidades JPA (Product, User, Role) con relaciones Many-to-Many
├── repositories/     # Interfaces de acceso a datos con Spring Data JPA
├── security/         # Configuración de seguridad, CORS, generación y validación de JWT
│   └── filter/       # Filtros personalizados (JwtAuthenticationFilter, JwtValidationFilter)
├── services/         # Lógica de negocio e implementación de servicios (UserDetailsService)
└── validation/       # Anotaciones y validadores personalizados contra base de datos
```

---

## ✨ Características Principales

* **Autenticación Stateless con JWT:** Implementación de filtros personalizados (`UsernamePasswordAuthenticationFilter` y `BasicAuthenticationFilter`) para emitir y validar tokens Bearer con expiración de 1 hora.
* **Control de Acceso Basado en Roles (RBAC):**
  * `PUBLIC`: Registro de usuarios estándar (`/api/users/register`), listado de usuarios y `/login`.
  * `ROLE_USER` y `ROLE_ADMIN`: Consulta de productos (`GET /api/products`, `GET /api/products/{id}`).
  * `ROLE_ADMIN`: Creación de usuarios administradores y operaciones de escritura sobre productos (`POST`, `PUT`, `PATCH`, `DELETE`).
* **Validaciones Avanzadas:**
  * Uso de grupos de validación (`ValidationGroups.Create` y `ValidationGroups.Update`) para diferenciar reglas entre creación y actualización.
  * Validadores personalizados conectados al repositorio para evitar duplicidad de `sku` y `username` en base de datos.
  * Soporte para actualizaciones parciales mediante `PATCH` y DTO dedicado.
* **Despliegue en la Nube (AWS):**
  * Empaquetado del artefacto ejecutable (`.jar`) con Maven y transferencia segura por `SCP` hacia instancia **EC2**.
  * Configuración de **Security Groups** para comunicación segura entre EC2 (puerto `8081`) y base de datos administrada **RDS MySQL** (puerto `3306`).

---

## 🔌 Endpoints Principales

### Autenticación y Usuarios

| Método | Endpoint | Acceso | Descripción |
| :--- | :--- | :--- | :--- |
| `POST` | `/login` | Público | Autentica credenciales y devuelve el token JWT en el body y header `Authorization`. |
| `POST` | `/api/users/register` | Público | Registra un nuevo usuario con rol `ROLE_USER` por defecto (contraseña encriptada con BCrypt). |
| `POST` | `/api/users` | `ADMIN` | Crea un usuario permitiendo asignar privilegios de administrador (`admin: true`). |
| `GET` | `/api/users` | Público | Lista los usuarios registrados (omitiendo contraseñas mediante `@JsonProperty(WRITE_ONLY)`). |

### Productos

| Método | Endpoint | Acceso | Descripción |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/products` | `USER`, `ADMIN` | Obtiene el listado completo de productos. |
| `GET` | `/api/products/{id}` | `USER`, `ADMIN` | Busca un producto por su ID. |
| `POST` | `/api/products` | `ADMIN` | Crea un nuevo producto validando SKU único y precio mínimo. |
| `PUT` | `/api/products/{id}` | `ADMIN` | Actualiza completamente un producto existente. |
| `PATCH` | `/api/products/{id}` | `ADMIN` | Actualiza parcialmente los campos enviados de un producto. |
| `DELETE` | `/api/products/{id}` | `ADMIN` | Elimina un producto de la base de datos. |

---

## ☁️ Despliegue en AWS (EC2 + RDS)

1. **Base de datos:** Creación de instancia MySQL en **Amazon RDS** permitiendo tráfico entrante en el puerto `3306` desde el Security Group de EC2.
2. **Empaquetado:** Generación del archivo `.jar` con `./mvnw clean package`.
3. **Servidor EC2:** Instancia **Amazon Linux 2023** con **Amazon Corretto 17** instalado, transferencia del `.jar` mediante `scp` y ejecución en puerto `8081`.

---

## 📸 Pruebas de Funcionamiento en AWS (Postman)

* **Autenticación y generación de JWT (`200 OK`):**

![Login JWT en AWS](login-aws.png)

* **Consulta protegida a `/api/products` conectada a RDS (`200 OK`):**

![Consulta de productos en AWS](products-aws.png)

---

## 👨‍💻 Autor

**[Jhonatan Armando Nuñez Yataco]**  
* Desarrollador Backend Junior | Java & Spring Boot  
* [LinkedIn](https://linkedin.com) | [GitHub](https://github.com)
