# NSBM Student Hub (Spring Boot 4 + Java 25)

Features:
- Student CRUD (REST)
- Pagination and sorting
- Role-based access control (roles stored in DB)
- Password encryption with BCrypt
- MySQL connectivity via Spring Data JPA

## Requirements
- Java 25
- Maven
- MySQL running locally

## Setup
1. Create database (optional because createDatabaseIfNotExist=true):
   ```sql
   CREATE DATABASE nsbm_student_hub;
   ```

2. Update credentials in:
   `src/main/resources/application.properties`

3. Run:
   ```bash
   mvn spring-boot:run
   ```

## Authentication (HTTP Basic)
A default admin user is created at startup:
- username: `admin`
- password: `admin123`

Register a normal user:
- POST `http://localhost:8080/api/auth/register`
  ```json
  { "username": "kavindu", "password": "pass123" }
  ```

## Student endpoints
- POST `/api/students` (ADMIN)
- GET `/api/students/{id}` (ADMIN or USER)
- GET `/api/students?page=0&size=10&sortBy=name&direction=asc` (ADMIN or USER)
- PUT `/api/students/{id}` (ADMIN)
- DELETE `/api/students/{id}` (ADMIN)
