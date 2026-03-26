# 🔐 Spring Security + JWT
## Authentication & Authorization with Spring Boot 3

## 📌 Project Information

| Item | Value |
|-----|------|
| Project | spring-security-jwt |
| Framework | Spring Boot 3.2.4 + Spring Security 6 |
| Authentication | JWT (JSON Web Token) — JJWT 0.11.5 |
| Database | MySQL — security_jwt_db |
| Java | Java 17 |
| API Documentation | Swagger UI / SpringDoc OpenAPI 2.2.0 |
| Main Package | ma.fstgm.security |

---

# 📖 Project Description

This project implements a complete **authentication and authorization system using JSON Web Tokens (JWT)** with **Spring Security 6 and Spring Boot 3**.

The application follows a **stateless architecture**, meaning that no HTTP session is stored on the server. Each request is authenticated using a **JWT token**.

## Main Features

- Authentication using **POST /api/auth/login**
- JWT token generation and validation
- Request filtering using **JwtAuthorizationFilter**
- Role-based access control
- Automatic admin user creation at application startup
- Interactive API documentation with **Swagger UI**

---

# 🏗 Project Architecture

## Package Structure

```
ma.fstgm.security
│
├── config
│   ├── SecurityConfig.java
│   ├── SwaggerConfig.java
│   └── DataInitializer.java
│
├── controller
│   └── web
│       └── AuthController.java
│
├── dto
│   └── LoginRequest.java
│
├── entities
│   ├── User.java
│   └── Role.java
│
├── jwt
│   ├── JwtUtil.java
│   └── JwtAuthorizationFilter.java
│
├── repositories
│   ├── UserRepository.java
│   └── RoleRepository.java
│
└── services
    └── CustomUserDetailsService.java
```

---

# 🔑 Authentication Flow

```
Client                          Server

POST /api/auth/login
{username, password}
        │
        ▼
AuthenticationManager.authenticate()
        │
CustomUserDetailsService.loadUserByUsername()
        │
BCryptPasswordEncoder.matches()
        │
JwtUtil.generateToken()
        │
        ▼
Response:
{
  token,
  username,
  type
}
```

Client sends protected requests with:

```
Authorization: Bearer <JWT_TOKEN>
```

The token is validated using **JwtAuthorizationFilter**.

---

# ⚙ Configuration

## application.properties

```
spring.application.name=spring-security-jwt
server.port=8080

spring.datasource.url=jdbc:mysql://localhost:3306/security_jwt_db
spring.datasource.username=root
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# JWT Configuration
jwt.secret=MySuperSecretKeyForJwtAuthenticationMohameded1234@
jwt.expiration=5400000
```

JWT expiration:

```
5400000 ms = 1 hour 30 minutes
```

---

# 🔐 Security Rules

| Endpoint | Access |
|--------|-------|
| /api/auth/** | Public |
| /swagger-ui/** | Public |
| /v3/api-docs/** | Public |
| /api/admin/** | ROLE_ADMIN |
| /api/user/** | ROLE_USER or ROLE_ADMIN |
| Others | Authentication required |

---

# ⚙ Installation

## Prerequisites

- Java 17+
- Maven 3.8+
- MySQL 8+
- Postman or Swagger UI

---

# 🗄 Database Setup

Create the database:

```sql
CREATE DATABASE security_jwt_db;
```

---

# ▶ Run the Application

```
mvn spring-boot:run
```

Application runs on:

```
http://localhost:8080
```

---

# 👤 Default Admin User

At the first startup, **DataInitializer** automatically creates an admin user.

```
username : admin
password : admin123
role     : ROLE_ADMIN
```

Passwords are encrypted using **BCryptPasswordEncoder**.

---

# 🧪 API Testing

## Login with curl

```
curl -X POST http://localhost:8080/api/auth/login \
-H "Content-Type: application/json" \
-d '{"username":"admin","password":"admin123"}'
```

Example response:

```
{
  "token": "JWT_TOKEN",
  "username": "admin",
  "type": "Bearer"
}
```

---

## Access Protected Endpoint

```
curl -X GET http://localhost:8080/api/admin/dashboard \
-H "Authorization: Bearer YOUR_TOKEN"
```

---

# 🧪 Testing with Postman

1. Create a **POST request**

```
POST /api/auth/login
```

Body → JSON

```
{
 "username":"admin",
 "password":"admin123"
}
```

2. Copy the returned **JWT token**

3. Create a **GET request**

Authorization → **Bearer Token** → paste token

---

# 📘 Swagger Documentation

Open in browser:

```
http://localhost:8080/swagger-ui/index.html
```

Steps:

1. Execute **POST /api/auth/login**
2. Copy the token
3. Click **Authorize**
4. Paste the token (without writing Bearer)
5. Test protected endpoints directly

---

# ✔ Test Cases

| Scenario | Expected Result |
|--------|----------------|
Login with correct credentials | 200 OK + JWT Token |
Login with wrong password | 401 Unauthorized |
Access /api/admin with admin token | 200 OK |
Access /api/admin without token | 403 Forbidden |
Access /api/admin with expired token | 403 Forbidden |
Access /api/user with admin token | 200 OK |

---

## Video demo : 



https://github.com/user-attachments/assets/26812c0d-edcb-44f4-b32f-faae5c115af4


# 📦 Main Maven Dependencies

- spring-boot-starter-web
- spring-boot-starter-security
- spring-boot-starter-data-jpa
- mysql-connector-j
- jjwt-api / jjwt-impl / jjwt-jackson
- springdoc-openapi-starter-webmvc-ui
- lombok

---

# ⚠ Security Note

This project is intended **for academic and educational purposes only**.

The JWT secret key is hardcoded in the configuration file.  
In a production environment, it should be stored in:

- Environment variables
- Secure secret managers (Vault, AWS Secrets Manager, etc.)
