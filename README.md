# Spring Security Demo

## Project Overview
A Spring Boot application demonstrating secure user registration, login, JWT-based authentication, and role-based authorization using Spring Security.

## Technologies Used
•⁠  ⁠Java 21
•⁠  ⁠Spring Boot
•⁠  ⁠Spring Security
•⁠  ⁠Spring Data JPA
•⁠  ⁠H2 Database
•⁠  ⁠Maven
•⁠  ⁠JWT (JSON Web Token)
•⁠  ⁠BCrypt Password Encoder

## Features Implemented
•⁠  ⁠User Registration API
•⁠  ⁠User Login API
•⁠  ⁠Password encryption using BCrypt
•⁠  ⁠JWT token generation
•⁠  ⁠JWT Authentication Filter
•⁠  ⁠Role-based authorization (ADMIN, INSTRUCTOR, STUDENT)
•⁠  ⁠Stateless session management
•⁠  ⁠H2 Database integration

## API Endpoints

| Method | Endpoint | Access |
|---|---|---|
| POST | /api/auth/register | Public |
| POST | /api/auth/login | Public |
| GET | /api/me | Authenticated |
| GET | /api/admin/test | ADMIN |
| GET | /api/courses | Authenticated |
| POST | /api/courses | INSTRUCTOR / ADMIN |

## Database Configuration
•⁠  ⁠Database: H2 In-Memory Database
•⁠  ⁠JDBC URL: jdbc:h2:mem:securitydb
•⁠  ⁠H2 Console: http://localhost:8080/h2-console
•⁠  ⁠Username: sa
•⁠  ⁠Password: Blank

Note: H2 in-memory database data resets when the application restarts.

## Security Configuration
•⁠  ⁠BCrypt password hashing
•⁠  ⁠JWT secret configured using JWT_SECRET environment variable
•⁠  ⁠Role-based access control
•⁠  ⁠CSRF disabled for stateless API security
•⁠  ⁠JWT-based request authentication

## How to Run
1.⁠ ⁠Open the project in IntelliJ IDEA.
2.⁠ ⁠Configure the JWT_SECRET environment variable.
3.⁠ ⁠Run SpringSeciurityDemoApplication.
4.⁠ ⁠Test APIs using Postman.

## Testing Completed
•⁠  ⁠User registration tested successfully.
•⁠  ⁠User login tested successfully.
•⁠  ⁠JWT authentication tested.
•⁠  ⁠Admin API tested.
•⁠  ⁠Instructor API tested.
•⁠  ⁠GitHub repository updated.

## Future Improvements
•⁠  ⁠Refresh Token functionality
•⁠  ⁠Logout functionality
•⁠  ⁠Account lock functionality
•⁠  ⁠Automated unit and integration testing

## Author
Diksha