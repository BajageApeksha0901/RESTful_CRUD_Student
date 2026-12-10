# Student Management RESTful API

A production-structured **Spring Boot REST API** for managing student records, built with **Spring Data JPA**, **PostgreSQL**, and **Lombok**. The application implements full CRUD operations, clean layered architecture, custom deletion confirmation responses, and **soft-delete** persistence so deleted records remain safely archived in the database.

---

## Features

* **Full CRUD Operations:** Create, retrieve, update, and delete student records via RESTful HTTP endpoints.
* **Soft-Delete Mechanism:** Marks student records as inactive/deleted rather than permanently removing rows from PostgreSQL, preserving historical data integrity.
* **Custom Deletion Responses:** Returns structured, informative confirmation messages upon record deletion.
* **Layered Architecture:** Clean separation of concerns across Controller, Service, Repository, and Entity layers.
* **Boilerplate Reduction:** Uses **Lombok** (`@Data`, `@NoArgsConstructor`, `@AllArgsConstructor`, etc.) for clean, maintainable domain models.

---

## Tech Stack

| Layer | Technology |
| :--- | :--- |
| **Language** | Java 17+ |
| **Framework** | Spring Boot (Spring Web, Spring Data JPA) |
| **Database** | PostgreSQL |
| **ORM / Persistence** | Hibernate / JPA |
| **Utilities** | Lombok |
| **Build Tool** | Maven (with Maven Wrapper) |

---

## Project Architecture

```text
RESTful_CRUD_Student/
├── src/
│   ├── main/
│   │   ├── java/com/example/student/
│   │   │   ├── Student.java              # JPA Entity mapped to PostgreSQL table with soft-delete flag
│   │   │   ├── StudentRepository.java    # Spring Data JPA interface for database queries
│   │   │   ├── StudentService.java       # Business logic, validation, and soft-delete handling
│   │   │   ├── StudentController.java    # REST endpoints and HTTP response handling
│   │   │   └── StudentApplication.java   # Main Spring Boot entry point
│   │   └── resources/
│   │       └── application.properties    # Database and JPA configuration
│   └── test/
│       └── java/com/example/student/
│           └── StudentApplicationTests.java
├── pom.xml                               # Maven dependencies and plugins
└── README.md
```

---

## Prerequisites

* **Java Development Kit (JDK):** Version 17 or higher
* **PostgreSQL:** Version 14 or higher (with pgAdmin or `psql` CLI)
* **Git** & **Maven** (or the included `./mvnw` wrapper)

---

## Setup & Installation

### 1. Clone the Repository
```bash
git clone [https://github.com/BajageApeksha0901/RESTful_CRUD_Student.git](https://github.com/BajageApeksha0901/RESTful_CRUD_Student.git)
cd RESTful_CRUD_Student
```

### 2. Create the PostgreSQL Database
Open **pgAdmin** or your PostgreSQL terminal and create a dedicated database:
```sql
CREATE DATABASE student_db;
```

### 3. Configure Application Properties
Open `src/main/resources/application.properties` and configure your PostgreSQL connection details:
```properties
spring.application.name=student

spring.datasource.url=jdbc:postgresql://localhost:5432/student_db
spring.datasource.username=postgres
spring.datasource.password=your_postgres_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```
*(Tip: If you use environment variables or a `.env` file locally, keep sensitive credentials out of version control.)*

### 4. Run the Application
**On Windows (PowerShell / CMD):**
```powershell
.\mvnw.cmd spring-boot:run
```

**On macOS / Linux:**
```bash
./mvnw spring-boot:run
```

The server will start on **`http://localhost:8080`**.

---

## API Reference & Examples

### Endpoints Overview

| HTTP Method | Endpoint | Description | Success Status |
| :--- | :--- | :--- | :--- |
| `POST` | `/students` | Create a new student record | `201 Created` / `200 OK` |
| `GET` | `/students` | Fetch all active (non-deleted) students | `200 OK` |
| `GET` | `/students/{id}` | Fetch an active student by ID | `200 OK` |
| `PUT` | `/students/{id}` | Update an existing student's details | `200 OK` |
| `DELETE` | `/students/{id}` | Soft-delete a student by ID | `200 OK` |

---

### Sample Requests & Responses

#### 1. Create a Student (`POST /students`)
**Request Body:**
```json
{
  "name": "Apeksha Bajage",
  "email": "apeksha@example.com",
  "course": "Computer Science"
}
```
**Response:**
```json
{
  "id": 1,
  "name": "Apeksha Bajage",
  "email": "apeksha@example.com",
  "course": "Computer Science",
  "deleted": false
}
```

#### 2. Get All Students (`GET /students`)
**cURL Example:**
```bash
curl -X GET http://localhost:8080/students
```

#### 3. Update a Student (`PUT /students/1`)
**Request Body:**
```json
{
  "name": "Apeksha Bajage",
  "email": "apeksha.updated@example.com",
  "course": "Backend Engineering"
}
```

#### 4. Soft-Delete a Student (`DELETE /students/1`)
**cURL Example:**
```bash
curl -X DELETE http://localhost:8080/students/1
```
**Response:**
```text
Student with ID 1 has been successfully deleted.
```

---

## Author
**Apeksha Bajage**  
GitHub: [@BajageApeksha0901](https://github.com/BajageApeksha0901)
