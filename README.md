# Student Registration and Management System

## 1. Project Description

Student Registration and Management System is a Spring MVC web application that allows users to register students, store their information in a PostgreSQL database, and view registered students.

The application uses Thymeleaf to render web pages, Spring MVC to handle HTTP requests, and plain JDBC to communicate with the database.

It also includes a bonus feature that allows users to retrieve and view an individual student using their ID.

## 2. Technologies Used

The following technologies and tools were used to develop this application:

- **Java 17+** – Programming language.
- **Spring Boot 3.3** – Application framework.
- **Spring MVC** – Handles web requests and responses.
- **Spring IoC Container** – Manages application objects and dependencies.
- **Thymeleaf** – Template engine for the user interface.
- **Jakarta Bean Validation** – Validates student information.
- **JDBC** – Connects the application to PostgreSQL.
- **PostgreSQL** – Relational database management system.
- **Maven** – Project build and dependency management.
- **HTML and CSS** – Frontend structure and styling.

## 3. Project Structure

The main project structure is organized as follows:

```text
StudentRegManagement/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── .../
│   │   │       ├── StudentRegManagementApplication.java
│   │   │       ├── Controller/
│   │   │       │   └── StudentController.java
│   │   │       ├── models/
│   │   │       │   └── Student.java
│   │   │       ├── Repository/
│   │   │       │   └── StudentRepository.java
│   │   │       ├── Services/
│   │   │       │   └── StudentService.java
│   │   │       └── DatabaseConfig.java
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       │   └── css/
│   │       ├── templates/
│   │       │   ├── register.html
│   │       │   └── Students.html
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
└── README.md
```

## 4. Database Configuration

The application uses PostgreSQL to store student information.

Create a PostgreSQL database before running the application:

```sql
CREATE DATABASE student_management;
```

Configure the database connection in `application.properties` using environment variables:

```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=org.postgresql.Driver
```

Set the following environment variables with your PostgreSQL credentials:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

## 5. How to Run the Application

Follow these steps to run the project locally.

### Prerequisites

Make sure you have installed:

- Java JDK 17 or later.
- Maven.
- PostgreSQL.
- IntelliJ IDEA or another Java IDE.

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Step 2: Open the Project

Open the cloned `StudentRegManagement` folder in IntelliJ IDEA.

### Step 3: Configure PostgreSQL

Create the database and configure the required environment variables.

### Step 4: Build the Application

Run:

```bash
mvn clean install
```

### Step 5: Start the Application

Run the main application class:

`StudentRegManagementApplication.java`

Alternatively, use:

```bash
mvn spring-boot:run
```

### Step 6: Access the Application

Open your browser and navigate to:

```text
http://localhost:8080
```

## 6. Spring IoC Container, Beans and Dependency Injection

The application uses the Spring IoC (Inversion of Control) container to manage application objects.

The main components include:

- **StudentController:** Handles incoming HTTP requests.
- **StudentService:** Contains the business logic.
- **StudentRepository:** Handles database operations.
- **DatabaseConfig:** Configures database-related components.

Spring manages these components as beans and injects their dependencies automatically through Dependency Injection.

This reduces tight coupling and makes the application easier to maintain and test.

## 7. Handler Mappings

The application uses Spring MVC annotations to map HTTP requests to controller methods.

The main mappings include:

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/` | Displays the registration page |
| POST | `/student/register` | Registers a new student |
| GET | `/students` | Displays all registered students |
| GET | `/student/{id}` | Displays an individual student by ID (Bonus) |

## 8. Application Features

- Student registration through a Thymeleaf form.
- Student information validation.
- Saving student records in PostgreSQL using JDBC.
- Displaying all registered students.
- Retrieving an individual student using their ID.
- Separation of controller, service, and repository responsibilities.
- Dependency Injection using the Spring IoC container.


## 9. Conclusion

The Student Registration and Management System demonstrates the practical application of Spring MVC, Spring IoC, Dependency Injection, Thymeleaf, JDBC, and PostgreSQL.

Through this project, we applied the concepts of web application development, database connectivity, request handling, and separation of application responsibilities.
