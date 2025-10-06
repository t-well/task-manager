# Task Manager API

A Spring Boot REST API for managing tasks with **JWT authentication** and **role-based access control**.

---

## Overview

This project provides a simple and secure backend for task management.  
It includes features such as user registration, login, task CRUD operations, and admin-level user management.

The API demonstrates:
- Clean REST endpoint design
- Secure JWT-based authentication
- Role-based access (USER / ADMIN)
- Data persistence via Spring Data JPA
- Validation and exception handling
- Interactive API documentation via Swagger

---

## Tech Stack

- **Java 17**
- **Spring Boot 3**
- **Spring Security**
- **Spring Data JPA (Hibernate)**
- **H2 / PostgreSQL**
- **JWT (io.jsonwebtoken)**
- **Swagger (springdoc-openapi)**

---

## Setup & Run

### 1. Clone repository
```
git clone https://github.com/yourusername/task-manager-api.git
cd task-manager-api
```
### 2. Configure application properties

Edit src/main/resources/application.properties:

```
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.jpa.hibernate.ddl-auto=update

jwt.secret=your_secret_key
jwt.expiration=36000000   # 10 hours (in milliseconds)

spring.h2.console.enabled=true
```

### 3. Run the project

mvn spring-boot:run

### 4. Access API documentation

Once running, open Swagger UI:

👉 http://localhost:8080/swagger-ui.html
## Authentication Flow
Register

```
POST /auth/register

{
  "username": "alice",
  "password": "mypassword"
}
```

Login

```
POST /auth/login

{
  "username": "alice",
  "password": "mypassword"
}
```

Response:

```
{
  "token": "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI..."
}
```

Include this token in all protected requests:

```
Authorization: Bearer <your_token>
```

## Endpoints Summary
```
Auth

Method	Endpoint	Description
POST	/auth/register	Register a new user
POST	/auth/login	Login and receive JWT token
```
```
Tasks (USER role)
Method	Endpoint	Description
GET	/tasks	Get all tasks for current user
GET	/tasks/{id}	Get a specific task (owned by user)
POST	/tasks	Create a new task
PUT	/tasks/{id}	Update task (only owner)
DELETE	/tasks/{id}	Delete task (only owner)
```
## Testing

The API was manually tested using Postman.

Basic unit tests exist for repositories and JWT utilities.

You can run all tests via:

```
mvn test
```

## Validation & Error Handling

All requests are validated using Jakarta Bean Validation (@NotBlank, @NotNull, etc.).


## Project Structure

```
src/main/java/com/portfolio/task_manager
 ┣ controller/        → REST endpoints
 ┣ model/             → JPA entities (User, Task)
 ┣ dto/               → Data transfer objects
 ┣ repository/        → Spring Data repositories
 ┣ service/           → Business logic layer
 ┣ security/          → JWT & Spring Security config
 ┣ util/              → Helpers (validation, JWT info)
 ┗ TaskManagerApplication.java
```
