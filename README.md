# Spring Security Demo

## Project Overview
A Spring Boot application demonstrating user registration, password encryption, and JWT-based authentication using Spring Security.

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
•⁠  ⁠Password encryption using BCrypt
•⁠  ⁠H2 Database integration
•⁠  ⁠JWT token generation implementation
•⁠  ⁠JWT Authentication Filter
•⁠  ⁠Role-based authorization
•⁠  ⁠Stateless session management

## API Endpoints

### 1. User Registration
*POST* ⁠ /api/auth/register ⁠

Request Body:
⁠ json
{
"name": "Diksha",
"email": "diksha@example.com",
"password": "Test@12345"
}
 ⁠

### 2. User Login
*POST* ⁠ /api/auth/login ⁠

Request Body:
⁠ json
{
"email": "diksha@example.com",
"password": "Test@12345"
}
 ⁠

## Database Configuration
Database: H2 In-Memory Database

JDBC URL:
⁠ jdbc:h2:mem:securitydb ⁠

H2 Console:
⁠ http://localhost:8080/h2-console ⁠

## Security Configuration
•⁠  ⁠BCrypt password hashing
•⁠  ⁠JWT secret configured through environment variable ⁠ JWT_SECRET ⁠
•⁠  ⁠Role-based access control
•⁠  ⁠CSRF disabled for stateless API security

## How to Run
1.⁠ ⁠Open the project in IntelliJ IDEA.
2.⁠ ⁠Configure the ⁠ JWT_SECRET ⁠ environment variable.
3.⁠ ⁠Run ⁠ SpringSeciurityDemoApplication ⁠.
4.⁠ ⁠Test APIs using Postman.

## Pending Work
•⁠  ⁠JWT login verification and token testing
•⁠  ⁠Refresh Token functionality
•⁠  ⁠Logout functionality
•⁠  ⁠Account Lock functionality
•⁠  ⁠Automated testing
•⁠  ⁠README and project cleanup

## Author
Diksha