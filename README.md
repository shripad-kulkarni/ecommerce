# E-commerce Platform

A modular Spring Boot REST API for an e-commerce platform, organized by domain modules for authentication, users, products, categories, carts, orders, payments, inventory, shipping, reviews, coupons, notifications, wishlists, and returns/refunds.

## Technology

- Java 21
- Spring Boot 4.2.1
- Spring Security and JWT
- Spring Data JPA
- MySQL
- Springdoc OpenAPI
- Maven

## Current Features

- User registration and login
- JWT access-token generation
- Authenticated token refresh
- Stateless Spring Security configuration
- BCrypt password encryption
- Global REST exception handling
- Swagger/OpenAPI documentation

Additional domain modules are included as package structure and can be implemented incrementally.

## Requirements

- Java 21 or later
- Maven 3.9+ (or use the included Maven Wrapper)
- MySQL

## Database Setup

Create a MySQL database:

```sql
CREATE DATABASE ecommerce_db;
```

Configure the database with environment variables or update `src/main/resources/application.properties`.

The application uses `root` by default and `spring.jpa.hibernate.ddl-auto=update`.

## Configuration

Set a strong JWT secret before running the application:

```powershell
$env:JWT_SECRET="replace-with-a-long-random-secret"
```

Database credentials can be supplied through Spring environment variables:

```powershell
$env:SPRING_DATASOURCE_URL="jdbc:mysql://localhost:3306/ecommerce_db"
$env:SPRING_DATASOURCE_USERNAME="root"
$env:SPRING_DATASOURCE_PASSWORD="your-password"
```

## Run

```powershell
.\mvnw.cmd spring-boot:run
```

The API is available at `http://localhost:8080`.

## API Documentation

Swagger UI: http://localhost:8080/swagger-ui.html

OpenAPI JSON: http://localhost:8080/v3/api-docs

## Authentication Endpoints

| Method | Endpoint | Access |
|---|---|---|
| `POST` | `/api/v1/auth/register` | Public |
| `POST` | `/api/v1/auth/login` | Public |
| `POST` | `/api/v1/auth/refresh` | Authenticated |
| `POST` | `/api/v1/auth/logout` | Authenticated |

Send the access token for protected endpoints:

```http
Authorization: Bearer <access-token>
```

## User Management Endpoints

| Method | Endpoint | Purpose | Access |
|---|---|---|---|
| `GET` | `/api/v1/users/me` | Get current user profile | Authenticated |
| `PUT` | `/api/v1/users/me` | Update current user profile | Authenticated |
| `PATCH` | `/api/v1/users/me/password` | Change password | Authenticated |
| `DELETE` | `/api/v1/users/me` | Deactivate current account | Authenticated |
| `GET` | `/api/v1/users/{id}` | Get user by ID | Admin |
| `GET` | `/api/v1/users` | Get all users | Admin |
| `PATCH` | `/api/v1/users/{id}/status` | Activate or deactivate a user | Admin |

## Tests

```powershell
.\mvnw.cmd test
```

## Project Structure

```text
src/main/java/com/ecommerce
├── auth
├── user
├── product
├── category
├── cart
├── order
├── payment
├── inventory
├── shipping
├── review
├── coupon
├── notification
├── wishlist
├── returnrefund
├── admin
├── infrastructure
└── common
```
