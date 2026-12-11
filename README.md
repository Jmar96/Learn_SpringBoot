# Spring Boot Todo API

![Java CI](https://github.com/Jmar96/Learn_SpringBoot/actions/workflows/ci.yml/badge.svg)

A simple RESTful API project built with Spring Boot to learn and practice backend development concepts such as CRUD operations, layered architecture, exception handling, DTOs, and database integration.

## 📚 Project Goal

This project was created for learning purposes and serves as a personal reference for building REST APIs using Spring Boot.

Current objectives:

- Create RESTful APIs
- Implement CRUD operations
- Understand MVC architecture
- Learn Service and Repository patterns
- Handle exceptions globally
- Use DTOs for request and response mapping
- Connect Spring Boot to a database
- Practice clean code and project structure
- Write JUnit 5 tests
- Run automated tests with GitHub Actions CI

Future objectives:

- Add Integration Testing
- Implement API documentation using Swagger/OpenAPI
- Add Authentication and Authorization with Spring Security
- Create a frontend application using React.js
- Deploy the application to a cloud platform
- Add continuous deployment (CD) pipelines

---

## 🚀 Features

### Current Features

- Create Todo
- Get All Todos
- Get Todo by ID
- Update Todo
- Delete Todo
- Global Exception Handling
- Request and Response DTOs
- Layered Architecture
- JUnit 5 Unit Testing
- GitHub Actions Continuous Integration

### Planned Features

- Integration Testing
- Pagination
- Sorting
- Search Functionality
- JWT Authentication
- React.js Frontend
- Docker Support
- Continuous Deployment

---

## 🏗️ Project Structure

```text
src/main/java/com/example/todo_api
│
├── controller
│   └── TodoController.java
│
├── dto
│   ├── TodoRequest.java
│   └── TodoResponse.java
│
├── exception
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
│
├── model
│   └── Todo.java
│
├── repository
│   └── TodoRepository.java
│
├── service
│   └── TodoService.java
│
└── TodoApiApplication.java
```

---

## 📂 Package Responsibilities

### controller
Handles incoming HTTP requests and returns responses to clients.

### dto
Contains request and response objects used for data transfer between the client and API.

### exception
Contains custom exceptions and global exception handlers.

### model
Represents the application's data entities.

### repository
Handles database operations using Spring Data JPA.

### service
Contains the business logic of the application.

---

## 🛠️ Technologies Used

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Maven
- MySQL / H2 Database
- Lombok (Optional)
- Postman
- JUnit 5
- GitHub Actions

### Future Technologies

- Mockito
- React.js
- Spring Security
- JWT Authentication
- Docker

---

## 📋 API Endpoints

| Method | Endpoint | Description |
|----------|----------|----------|
| POST | /api/todos | Create a Todo |
| GET | /api/todos | Get All Todos |
| GET | /api/todos/{id} | Get Todo by ID |
| PUT | /api/todos/{id} | Update Todo |
| DELETE | /api/todos/{id} | Delete Todo |

---

## 🧪 Testing

The project uses JUnit 5 and Maven to run automated tests.

Run the test suite locally from the repository root:

```bash
cd todo-api
mvn test
```

Current tests cover application startup and service behavior. Additional repository, controller, and integration tests can be added under `todo-api/src/test/java`.

---

## ⚙️ Continuous Integration

GitHub Actions automatically runs the JUnit test suite for every push or pull request targeting the `main` branch.

The CI workflow is defined in `.github/workflows/ci.yml` and:

- Checks out the repository
- Sets up Java 21 using Temurin
- Caches Maven dependencies
- Runs `mvn -B test` from the `todo-api` module

The CI status badge at the top of this README shows whether the latest workflow run passed or failed.

---

## 🌐 Future React.js Frontend

A React.js web application will be developed to interact with this API.

Planned features:

- Todo Dashboard
- Add Todo Form
- Edit Todo
- Delete Todo
- Search and Filtering
- Responsive Design
- Authentication

---

## 📈 Learning Progress Roadmap

- ✅ Spring Boot Setup
- ✅ CRUD Operations
- ✅ DTO Implementation
- ✅ Exception Handling
- ✅ Layered Architecture
- ✅ JUnit Testing
- ✅ GitHub Actions CI
- ⏳ Spring Security
- ⏳ JWT Authentication
- ⏳ React.js Frontend
- ⏳ Docker Deployment
- ⏳ Continuous Deployment

---

## 🎯 Author

Built as part of my Spring Boot learning journey to gain hands-on experience in backend development and prepare for full-stack development with React.js.
