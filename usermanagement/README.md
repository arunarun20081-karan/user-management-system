# User Management System

A Java Full Stack web application for managing user accounts.

## Technologies Used
- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- HTML, CSS and JavaScript
- Eclipse IDE

## Features
- User registration
- Login and logout
- User dashboard
- Add, view, edit and delete users
- Search users by name

## How to Run
1. Install Java 21 and MySQL.
2. Configure the MySQL database connection in `application.properties`.
3. Open the project in Eclipse.
4. Run the Spring Boot application.
5. Open `http://localhost:8080` in the browser.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /users | View all users |
| POST | /users | Add a new user |
| PUT | /users/{id} | Update a user |
| DELETE | /users/{id} | Delete a user |
| POST | /users/login | User login |


## Project Structure
- controller: Handles API requests
- service: Contains business logic
- repository: Communicates with MySQL
- model: Defines the User entity
- static: Contains the frontend files
- application.properties: Database configuration

## Future Enhancements
- Add role-based access for admin and users.
- Add pagination to the user list.
- Add automated tests.

## Screenshots

### Login Page
![Login Page](login.png.png)

### Dashboard
![Dashboard](dashboard.png)








