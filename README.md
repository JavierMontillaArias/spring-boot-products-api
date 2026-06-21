# Spring Boot Products API

A REST API for managing a product catalog, built while learning Spring Boot.
Implements a full CRUD with field validation, externalized error messages, and a clean layered architecture.

## Tech Stack

- Java 17
- Spring Boot 3.5
- Spring Data JPA / Hibernate
- MySQL
- Jakarta Bean Validation
- Maven

## Architecture
controller → service (interface + impl) → repository → entity (JPA)

## Features

- Full CRUD for products (Create, Read, Update, Delete)
- Field validation with Jakarta Bean Validation (`@NotEmpty`, `@NotNull`, `@Min`, `@Size`)
- Validation error messages externalized in `messages.properties`
- Centralized validation handling: field errors are mapped and returned as a clean JSON response (400 Bad Request)
- Semantic HTTP responses (200, 201, 404)
- Transaction management with `@Transactional`

## Endpoints

| Method | Endpoint              | Description                          |
|--------|------------------------|--------------------------------------|
| GET    | `/api/products`        | List all products                    |
| GET    | `/api/products/{id}`   | Get a product by ID                  |
| POST   | `/api/products`        | Create a new product                 |
| PUT    | `/api/products/{id}`   | Update an existing product           |
| DELETE | `/api/products/{id}`   | Delete a product                     |

## Setup

1. Clone the repository
2. Copy `src/main/resources/application.properties.example` to `application.properties`
3. Fill in your own MySQL credentials
4. Run the application:

```bash
mvn spring-boot:run
```

## Status

This is a learning project built to practice Spring Boot fundamentals: REST APIs, JPA/Hibernate,
Bean Validation, and layered architecture. It's not intended for production use — no authentication,
no DTOs, no test coverage yet. Next steps would include adding Spring Security and DTOs to decouple
the API layer from the JPA entities.

## Author

**Javier Montilla Arias**
[GitHub](https://github.com/JavierMontillaArias) · [LinkedIn](https://www.linkedin.com/in/javier-montilla-arias/)