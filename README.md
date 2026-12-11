# Spring Boot Todo API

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

Future objectives:

- Add Unit Testing using JUnit
- Add Integration Testing
- Implement API documentation using Swagger/OpenAPI
- Add Authentication and Authorization with Spring Security
- Create a frontend application using React.js
- Deploy the application to a cloud platform
- Learn CI/CD pipelines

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

### Planned Features

- Unit Testing with JUnit
- Integration Testing
- Pagination
- Sorting
- Search Functionality
- JWT Authentication
- React.js Frontend
- Docker Support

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

### Future Technologies

- JUnit 5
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

## 🧪 Future Testing Plans

The next phase of this project is to implement automated testing using JUnit.

Planned tests include:

- Service Layer Testing
- Repository Testing
- Controller Testing
- Integration Testing
- API Response Validation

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
- ⏳ JUnit Testing
- ⏳ Spring Security
- ⏳ JWT Authentication
- ⏳ React.js Frontend
- ⏳ Docker Deployment
- ⏳ CI/CD Pipeline

---

## 🎯 Author

Built as part of my Spring Boot learning journey to gain hands-on experience in backend development and prepare for full-stack development with React.js.
