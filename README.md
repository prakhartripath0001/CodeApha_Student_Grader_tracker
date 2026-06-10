# Student Grade Tracker

A simple Spring Boot REST API for tracking and managing student grades.

## Features

- Add a new student with their name and score
- Retrieve a list of all students
- Retrieve a specific student by ID
- Delete a student by ID
- Get a summary report including average, highest, lowest scores, and total student count

## Technologies Used

- Java 17
- Spring Boot 3
- Spring Data JPA
- H2 In-Memory Database
- Maven

## Prerequisites

- Java 17 or higher installed on your machine.
- Maven (optional, as the project includes the Maven Wrapper `mvnw`).

## Getting Started

### 1. Clone or Download the Project
Make sure you have the project files in a directory on your machine.

### 2. Run the Application

You can run the application directly from the terminal using the Maven Wrapper.

**On Mac/Linux:**
```bash
./mvnw spring-boot:run
```

**On Windows:**
```cmd
mvnw.cmd spring-boot:run
```

Alternatively, you can open the project in your favorite IDE (like IntelliJ IDEA, Eclipse, or Android Studio) and run the `StudentGradeTrackerApplication.java` main class.

The application will start on `http://localhost:8080`.

## API Endpoints

The API is exposed at `http://localhost:8080/students`.

| Method | Endpoint | Description | Request Body Example |
|---|---|---|---|
| POST | `/students` | Add a new student | `{"name": "John Doe", "score": 85.5}` |
| GET | `/students` | Get all students | None |
| GET | `/students/{id}` | Get student by ID | None |

*(Note: Endpoints for delete and summary report need to be added to the StudentController).*

## Database

This application uses the H2 in-memory database. All data is stored in memory and will be lost when the application is restarted. You don't need to install or configure any external database to run this application.