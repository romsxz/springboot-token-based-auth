# Spring Boot Token-Based Authentication

A production-ready Spring Boot 3.4 JWT token-based authentication system with role-based access control (RBAC) and fine-grained permissions.

## Tech Stack

| Technology | Version |
|---|---|
| Java | 17 |
| Spring Boot | 3.4.3 |
| Spring Security | 6.x |
| Spring Data JPA | 3.x |
| JJWT (JWT) | 0.12.6 |
| Lombok | Latest |
| H2 Database | Runtime |
| JUnit 5 + Mockito | Latest |

## Features

- **JWT Authentication** – Stateless authentication using signed JWT tokens
- **Role-Based Access Control** – `ADMIN`, `MANAGER`, `USER` roles
- **Fine-Grained Permissions** – Each role carries specific permissions (e.g., `admin:read`, `manager:write`)
- **Global Exception Handling** – Consistent error responses across the application
- **Request Validation** – Bean validation with detailed error messages
- **Data Seeding** – Default users seeded on startup

## Roles & Permissions

| Role    | Permissions |
|---------|-------------|
| USER    | user:read, user:write, user:update, user:delete |
| MANAGER | manager:*, user:* |
| ADMIN   | admin:*, manager:*, user:* |

## Project Structure

```
src/
├── main/
│   ├── java/com/auth/
│   │   ├── config/               # Security, Application, DataInitializer config
│   │   ├── controller/           # REST controllers (Auth, User, Admin, Manager)
│   │   ├── domain/
│   │   │   ├── entity/           # User, Role enum, Permission enum
│   │   │   └── repository/       # JPA repositories
│   │   ├── dto/
│   │   │   ├── request/          # RegisterRequest, LoginRequest
│   │   │   └── response/         # AuthResponse, ApiResponse, UserResponse
│   │   ├── exception/            # Custom exceptions + GlobalExceptionHandler
│   │   └── security/             # JwtService, JwtFilter, EntryPoint, AccessDeniedHandler
│   └── resources/
│       └── application.yml
└── test/
    └── java/com/auth/
        ├── controller/           # MockMvc integration tests
        ├── security/             # JwtService unit tests
        └── service/              # Service layer unit tests (Mockito)
```

## Getting Started

### Prerequisites

- Java 17+
- Maven 3.6+

### Run the Application

```bash
mvn spring-boot:run
```

The server starts on `http://localhost:8080`.

### Swagger UI (API Testing)

Interactive API documentation is available at: **`http://localhost:8080/swagger-ui.html`**

#### How to test with Swagger UI:
1. Open `http://localhost:8080/swagger-ui.html`
2. Under **Authentication**, call `POST /api/v1/auth/login` with a seeded user
3. Copy the `access_token` from the response
4. Click the **Authorize** 🔒 button at the top right
5. Enter `Bearer <paste_token_here>` and click **Authorize**
6. All protected endpoints are now unlocked for testing

The raw OpenAPI spec (JSON) is available at: `http://localhost:8080/v3/api-docs`

### H2 Console

Access the in-memory database console at: `http://localhost:8080/h2-console`  
- JDBC URL: `jdbc:h2:mem:authdb`
- Username: `sa`
- Password: *(empty)*

## API Endpoints

### Auth (Public)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/auth/register` | Register a new user |
| POST | `/api/v1/auth/login` | Login and receive JWT |

### Users (Protected)

| Method | Endpoint | Role Required | Description |
|--------|----------|---------------|-------------|
| GET | `/api/v1/users/me` | Any authenticated | Get current user profile |
| GET | `/api/v1/users` | ADMIN | Get all users |
| GET | `/api/v1/users/{id}` | ADMIN | Get user by ID |
| DELETE | `/api/v1/users/{id}` | ADMIN | Delete user |

### Admin (Protected)

| Method | Endpoint | Permission Required |
|--------|----------|---------------------|
| GET | `/api/v1/admin` | `admin:read` |

### Manager (Protected)

| Method | Endpoint | Permission Required |
|--------|----------|---------------------|
| GET | `/api/v1/manager` | `manager:read` |

## Default Seeded Users

| Email | Password | Role |
|-------|----------|------|
| admin@example.com | Admin@1234 | ADMIN |
| manager@example.com | Manager@1234 | MANAGER |
| user@example.com | User@1234 | USER |

## Example Requests

### Register

```http
POST /api/v1/auth/register
Content-Type: application/json

{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john@example.com",
  "password": "SecurePass@123",
  "role": "USER"
}
```

### Login

```http
POST /api/v1/auth/login
Content-Type: application/json

{
  "email": "admin@example.com",
  "password": "Admin@1234"
}
```

### Authenticated Request

```http
GET /api/v1/users/me
Authorization: Bearer <your-jwt-token>
```

## Running Tests

```bash
mvn test
```

## Configuration

All JWT and security settings are in `src/main/resources/application.yml`:

```yaml
application:
  security:
    jwt:
      secret-key: <base64-encoded-256-bit-key>
      expiration: 86400000  # 24 hours in ms
```

> **Note:** For production, move `secret-key` to environment variables or a secrets manager.
