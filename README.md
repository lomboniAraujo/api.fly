# API.FLY – Spring Boot CRUD API 🚀

> A complete CRUD REST API developed with Spring Boot to showcase backend development skills and software engineering best practices.

[![Java](https://img.shields.io/badge/Java-17-blue)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.x-brightgreen)](https://spring.io/projects/spring-boot)
[![License](https://img.shields.io/badge/License-MIT-yellow)](LICENSE)

## About

This project was created as part of a backend portfolio to demonstrate the development of scalable REST APIs using the Spring ecosystem. It follows clean architecture principles, layered structure, validation, global exception handling, and API documentation.

## Features

- Create, Read, Update and Delete (CRUD)
- RESTful API
- Input Validation
- Global Exception Handling
- Layered Architecture
- Database Integration (MySQL)
- Swagger/OpenAPI Documentation
- Clean Code Principles

## Technologies

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Maven
- MySQL
- Lombok
- Validation (Jakarta Bean Validation)
- Swagger / OpenAPI (springdoc)
- Git & GitHub

## Project Structure

The project follows a simple, layered architecture with the following folders:

- `controller` - REST controllers
- `service` - Business logic
- `repository` - Spring Data JPA repositories
- `model` - JPA entities
- `dto` - Data transfer objects
- `exception` - Custom exceptions and global handlers
- `config` - Application and Swagger/OpenAPI configuration
- `resources` - `application.properties`, static assets

## Requirements

- Java 17 JDK
- Maven 3.8+
- Optional: MySQL 8.x or compatible database for production use

## Running the Project

1. Clone the repository:

```bash
git clone https://github.com/<your-username>/api.fly.git
cd api.fly
```

2. Start the app locally with the default development profile:

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`.

3. Check the health endpoint:

```bash
curl http://localhost:8080/api/health
```

The dev profile uses an embedded H2 database, so you can run the API without additional setup. For production, configure MySQL in `src/main/resources/application.properties` or a dedicated profile.

## API Documentation

Swagger UI is available at:

`http://localhost:8080/swagger-ui/index.html`

Use the interactive docs to explore endpoints, request/response models and try the API.

## Learning Goals

- REST API Development
- Spring Boot Fundamentals
- JPA & Hibernate
- Database Integration
- Software Architecture & Layering
- Clean Code and Best Practices
- Git Workflow and Project Structuring

## Author

**Tayná Araujo Lomboni da Silva**

Software Engineering Student

Backend Developer | Java | Spring Boot

GitHub Portfolio Project ⭐

