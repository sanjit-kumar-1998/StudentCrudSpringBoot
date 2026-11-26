# Student CRUD Application

A RESTful backend application developed using Java and Spring Boot to perform CRUD operations on student records.

## Technologies Used

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- PostgreSQL
- Maven
- Postman

## Features

- Create a student record
- Retrieve a student by ID
- Retrieve all students
- Update student details
- Delete a student permanently
- Soft delete student records
- Search students by name
- RESTful API development
- JSON request and response handling
- HTTP status code handling

## API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/students/create` | Create student |
| GET | `/api/students/get/{id}` | Get student by ID |
| GET | `/api/students/getAll` | Get all students |
| PUT | `/api/students/update/{id}` | Update student |
| DELETE | `/api/students/delete/{id}` | Permanently delete student |
| PATCH | `/api/students/delete-soft/{id}` | Soft delete student |
| GET | `/api/students/search?name=John` | Search students by name |

## How to Run

1. Clone this repository.
2. Open the project in IntelliJ IDEA.
3. Configure the database connection in `application.properties`.
4. Update database credentials if required.
5. Run the Spring Boot application.
6. Test API endpoints using Postman.

## Project Purpose

This project was developed to practice Spring Boot REST API development, CRUD operations, dependency injection, service-layer architecture, and database integration.