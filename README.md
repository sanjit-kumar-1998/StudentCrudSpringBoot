# Student CRUD Application

A RESTful backend application developed using Java and Spring Boot to perform CRUD operations on student records. This project follows a layered architecture and implements centralized exception handling and input validation to ensure reliable API operations.

## Technologies Used

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Jakarta Bean Validation
- Postman

## Features

- Create a student record
- Retrieve a student by ID
- Retrieve all students
- Update student details
- Delete student records permanently (Hard Delete)
- Delete student records without removing them from the database (Soft Delete)
- Search students by name
- Input validation using Jakarta Bean Validation
- Global exception handling using `@RestControllerAdvice`
- Custom exception handling
- Centralized error response management
- Appropriate HTTP status code handling
- JSON request and response handling
- Layered architecture (Controller, Service, Repository)

## API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/students` | Create a student |
| GET | `/api/students/{id}` | Get student by ID |
| GET | `/api/students` | Get all students |
| PUT | `/api/students/{id}` | Update student details |
| DELETE | `/api/students/{id}` | Permanently delete a student |
| PATCH | `/api/students/delete-soft/{id}` | Soft delete a student |
| GET | `/api/students/search?name=John` | Search students by name |

## Exception Handling and Validation

- Implemented global exception handling using `@RestControllerAdvice`.
- Used `@ExceptionHandler` to handle different types of exceptions centrally.
- Created custom exceptions for application-specific error scenarios.
- Implemented request validation using Jakarta Bean Validation annotations.
- Used `@Valid` to validate incoming request payloads.
- Handled invalid input, missing records, duplicate records, and unexpected exceptions.
- Returned meaningful error messages with appropriate HTTP status codes.

## Project Architecture

The application follows a layered architecture:

- **Controller Layer:** Handles incoming HTTP requests and API responses.
- **Service Layer:** Contains business logic and application validations.
- **Repository Layer:** Handles database operations using Spring Data JPA.
- **DTO Layer:** Manages request and response data transfer.
- **Exception Layer:** Handles application exceptions centrally.

## How to Run

1. Clone this repository.
2. Open the project in IntelliJ IDEA.
3. Configure your PostgreSQL database connection in `application.properties`.
4. Update the database name, username, and password.
5. Make sure PostgreSQL is running.
6. Run the Spring Boot application.
7. Test the REST APIs using Postman.

## Project Purpose

This project was developed to strengthen practical knowledge of Java and Spring Boot backend development, including REST API development, CRUD operations, dependency injection, layered architecture, database integration, DTOs, input validation, and global exception handling.