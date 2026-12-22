# Spring Security Demo

## Project Overview
This project is a Spring Boot application that demonstrates user registration, login, password encryption, and role-based access control.

## Technologies Used
•⁠  ⁠Java 21
•⁠  ⁠Spring Boot
•⁠  ⁠Spring Security
•⁠  ⁠Spring Data JPA
•⁠  ⁠H2 Database
•⁠  ⁠Maven
•⁠  ⁠Postman
•⁠  ⁠BCrypt Password Encoder

## Features
•⁠  ⁠User Registration API
•⁠  ⁠User Login API
•⁠  ⁠Password encryption using BCrypt
•⁠  ⁠Duplicate email validation
•⁠  ⁠User authentication
•⁠  ⁠Role-based authorization
•⁠  ⁠Protected Admin APIs
•⁠  ⁠HTTP error handling (400, 401, 403, 409)

## API Endpoints

### 1. User Registration
POST ⁠ /api/auth/register ⁠

Request:
⁠ json
{
"name": "Diksha",
"email": "diksha@example.com",
"password": "Test@12345"
}
 ⁠

Success Response: ⁠ 201 Created ⁠

### 2. User Login
POST ⁠ /api/auth/login ⁠

Request:
⁠ json
{
"email": "diksha@example.com",
"password": "Test@12345"
}
 ⁠

Success Response: ⁠ 200 OK ⁠

### 3. Admin API
GET ⁠ /api/admin/test ⁠

Access is restricted to users with the ADMIN role.

## Security Features
•⁠  ⁠Passwords are stored using BCrypt hashing.
•⁠  ⁠Duplicate email registration is prevented.
•⁠  ⁠Invalid login credentials return 401 Unauthorized.
•⁠  ⁠Restricted access returns 403 Forbidden.
•⁠  ⁠Admin endpoints require ADMIN role.

## How to Run
1.⁠ ⁠Install Java 21.
2.⁠ ⁠Open the project in IntelliJ IDEA.
3.⁠ ⁠Reload Maven dependencies.
4.⁠ ⁠Run the main Spring Boot application class.
5.⁠ ⁠Test APIs using Postman.

## Testing Results
•⁠  ⁠Registration: 201 Created
•⁠  ⁠Login: 200 OK
•⁠  ⁠Invalid Password: 401 Unauthorized
•⁠  ⁠Access Restriction: 403 Forbidden
•⁠  ⁠Duplicate Email: 409 Conflict

## Database
H2 Database is used for development and testing.

## Author
Diksha