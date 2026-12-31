# Student Management System

### Java 22 | Spring Boot | Spring Data JPA | Hibernate | MySQL | REST APIs

A backend application developed using Java and Spring Boot to manage student records through RESTful APIs. This project demonstrates practical implementation of CRUD operations, layered architecture, database integration, and backend development concepts.

---

## Project Overview

The Student Management System provides REST APIs to create, retrieve, update, and delete student records. It uses Spring Data JPA and Hibernate for database operations and MySQL for persistent data storage.

The application follows a layered architecture to maintain separation between API handling, business logic, and database access.

## Key Features

- Create new student records.
- Retrieve student details by ID.
- Retrieve all student records.
- Update existing student information.
- Permanently delete student records.
- Soft delete student records.
- MySQL database integration.
- RESTful API development.

---

## Technology Stack Architecture

The following diagram illustrates the technologies used in this project and their roles in the application.

```mermaid
flowchart TD
    A["Java 22<br/>Backend Language"] --> B["Spring Boot<br/>Application Framework"]
    B --> C["Spring Data JPA<br/>Data Access"]
    B --> D["Hibernate<br/>ORM"]
    C --> E[("MySQL<br/>Database")]
    D --> E
    F["Maven<br/>Build Tool"] -.-> B
    G["Postman<br/>API Testing"] -.-> B
```

### Technologies Used

- **Java 22:** Backend programming language.
- **Spring Boot:** Backend application framework.
- **Spring Data JPA:** Database access and persistence.
- **Hibernate:** Object-relational mapping.
- **MySQL:** Relational database.
- **Maven:** Build and dependency management.
- **Postman:** REST API testing.

---

## System Architecture

The application follows a layered architecture to organize the backend components and manage the flow of data.

```mermaid
flowchart TD
    A["Client / Postman"] -->|"HTTP Request"| B["StudentController"]
    B --> C["StudentService"]
    C --> D["StudentRepository"]
    D -->|"JPA / Hibernate"| E[("MySQL Database")]
    E --> D
    D --> C
    C --> B
    B -->|"JSON Response"| A
```

### Architecture Components

**1. Controller Layer – StudentController**
- Handles incoming HTTP requests.
- Exposes REST API endpoints.
- Returns API responses.

**2. Service Layer – StudentService**
- Contains student management business logic.
- Coordinates operations between the controller and repository.

**3. Repository Layer – StudentRepository**
- Uses Spring Data JPA.
- Performs database operations.

**4. Database Layer – MySQL**
- Stores student records.
- Maintains persistent application data.

---

## REST API Documentation

**Base URL**

```text
http://localhost:8080
```

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/students/create` | Create a student |
| GET | `/api/students/get/{id}` | Retrieve student by ID |
| GET | `/api/students/getAll` | Retrieve all students |
| PUT | `/api/students/update/{id}` | Update student details |
| DELETE | `/api/students/delete/{id}` | Permanently delete a student |
| PATCH | `/api/students/delete-soft/{id}` | Soft delete a student |

---

## Database Configuration

The project uses MySQL with a database named `students`.

Create the database:

```sql
CREATE DATABASE students;
```

Configure your local database connection in:

`src/main/resources/application.properties`

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/students
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

**Security Note:** Use your own local credentials. Never upload database passwords, API keys, or other sensitive information to a public repository.

---

## Getting Started

### Prerequisites

Make sure you have installed:

- Java JDK 22
- MySQL Server
- Git
- VS Code or IntelliJ IDEA
- Postman

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Step 2: Open the Project

Open the cloned project directory in VS Code or IntelliJ IDEA.

### Step 3: Create the Database

```sql
CREATE DATABASE students;
```

### Step 4: Configure MySQL

Update your database username and password in `application.properties`.

### Step 5: Run the Application

For Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

For Linux/macOS:

```bash
./mvnw spring-boot:run
```

### Step 6: Test the APIs

Use Postman to test the available REST API endpoints.

Application URL:

`http://localhost:8080`

---

## Skills Demonstrated

- Java Programming
- Object-Oriented Programming
- Spring Boot
- RESTful API Development
- CRUD Operations
- Spring Data JPA
- Hibernate and ORM
- MySQL Database Integration
- Layered Architecture
- Maven
- API Testing with Postman

---

## Future Enhancements

- Implement input validation.
- Add centralized exception handling.
- Integrate Spring Security and JWT authentication.
- Implement pagination and sorting.
- Develop a frontend dashboard.
- Add automated unit and integration testing.

---

## Author

**Saurabh Kumar**

Aspiring Java Backend Developer | Java | Spring Boot | MySQL

- **GitHub:** [Saurabh Kumar](https://github.com/Saurabhkumar12012003)
- **LinkedIn:** [Connect with me](https://www.linkedin.com/in/saurabh-kumar-7b1a36409/)
- **LeetCode:** [View Profile](https://leetcode.com/u/Saurabh9820/)

---

*Built with Java and Spring Boot as a practical backend development project.*