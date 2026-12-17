# Spring Boot Todo API

![Full-Stack CI/CD](https://github.com/Jmar96/Learn_SpringBoot/actions/workflows/ci.yml/badge.svg)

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
- Automate backend and frontend checks and publish Docker images with GitHub Actions CI/CD
- Secure API endpoints with Spring Security and JWT authentication
- Build a React.js web app with Vite to view and manage Todos

Future objectives:

- Add Integration Testing
- Implement API documentation using Swagger/OpenAPI
- Deploy the application to a cloud platform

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
- Full-Stack GitHub Actions CI/CD
- Docker Desktop Containerization
- Spring Security with stateless JWT authentication
- User registration, login, and logout
- Protected Todo endpoints requiring a valid JWT
- Automatic cleanup of expired revoked JWTs
- React.js and Vite web app for registering, logging in, and viewing and managing Todos

### Planned Features

- Integration Testing
- Pagination
- Sorting
- Search Functionality

---

## 🏗️ Project Structure

```text
Learn_SpringBoot/
├── .github/
│   └── workflows/
│       └── ci.yml                         # Tests/builds both apps and publishes Docker images to GHCR
├── .gitignore                              # Excludes generated Java/build artifacts
├── README.md                              # Project overview, setup, API, Docker, and CI documentation
├── docker-compose.yml                     # Runs the PostgreSQL, Spring Boot API, and React/Nginx services
├── todo-api/                               # Spring Boot REST API module
    ├── .gitattributes                      # Sets consistent line endings for wrapper scripts
    ├── .gitignore                          # Excludes module build output and IDE files
    ├── Dockerfile                         # Multi-stage image build for the Spring Boot application
    ├── HELP.md                             # Spring Initializr references and setup notes
    ├── pom.xml                             # Maven dependencies, Java version, and build configuration
    ├── mvnw                                # Maven Wrapper for macOS/Linux
    ├── mvnw.cmd                            # Maven Wrapper for Windows
    ├── .mvn/wrapper/
    │   └── maven-wrapper.properties        # Maven Wrapper distribution configuration
    └── src/
        ├── main/
        │   ├── java/com/example/todo_api/
        │   │   ├── TodoApiApplication.java # Application entry point; enables scheduled tasks
        │   │   ├── controller/
        │   │   │   ├── AuthController.java # User registration, login, and logout endpoints
        │   │   │   └── TodoController.java # REST endpoints for Todo operations
        │   │   ├── dto/
        │   │   │   ├── TodoRequest.java    # Todo data accepted from API requests
        │   │   │   └── TodoResponse.java   # Todo data returned by the API
        │   │   ├── exception/
        │   │   │   ├── GlobalExceptionHandler.java # Maps application errors to HTTP responses
        │   │   │   └── ResourceNotFoundException.java # Exception for missing resources
        │   │   ├── model/
        │   │   │   ├── AppUser.java         # User entity and stored password hash
        │   │   │   ├── RevokedToken.java    # Revoked JWT and its expiration time
        │   │   │   └── Todo.java            # Todo entity associated with its owner
        │   │   ├── repository/
        │   │   │   ├── AppUserRepository.java # User persistence and username lookup
        │   │   │   ├── RevokedTokenRepository.java # Revoked-token lookup and expiry cleanup
        │   │   │   └── TodoRepository.java  # Todo persistence scoped to its owner
        │   │   ├── security/
        │   │   │   ├── JwtAuthFilter.java   # Validates Bearer tokens and authenticates requests
        │   │   │   ├── JwtService.java      # Creates, validates, and reads JWTs
        │   │   │   ├── SecurityConfig.java  # Configures stateless security, password hashing, and CORS
        │   │   │   └── TokenCleanupScheduler.java # Deletes expired revoked-token records hourly
        │   │   └── service/
        │   │       └── TodoService.java     # Todo business logic and user-specific access
        │   └── resources/
        │       └── application.properties   # PostgreSQL connection and application/JWT settings
        └── test/
            ├── java/com/example/todo_api/
            │   ├── TodoApiApplicationTests.java # Spring application context test
            │   └── service/
            │       └── TodoServiceTest.java # Unit tests for Todo service behavior
            └── resources/
                └── application.properties   # H2 in-memory database and test JWT settings
└── todo-web/                               # React 19 frontend built with Vite
    ├── .dockerignore                       # Excludes dependencies, build output, and Git files from image context
    ├── .gitignore                          # Ignores node_modules, build output, and local files
    ├── Dockerfile                         # Builds the frontend and serves it with Nginx
    ├── eslint.config.js                    # JavaScript and React lint rules
    ├── index.html                          # Vite HTML entry point
    ├── nginx.conf                          # Nginx config with SPA route fallback
    ├── package.json                        # npm scripts and frontend dependencies
    ├── package-lock.json                   # Locked npm dependency versions
    ├── README.md                           # Vite starter documentation
    ├── vite.config.js                      # Vite configuration with the React plugin
    ├── public/
    │   ├── favicon.svg                     # Browser tab icon
    │   └── icons.svg                       # SVG icon definitions
    └── src/
        ├── App.jsx                         # Routes users between login, registration, and Todo pages
        ├── api.js                          # Shared API URL and JWT authorization headers
        ├── App.css                         # Styles for the authentication and Todo pages
        ├── index.css                       # Vite starter global styles (not currently imported)
        ├── main.jsx                        # React application entry point and router mount
        ├── pages/
        │   ├── LoginPage.jsx               # Login form and JWT session setup
        │   ├── RegisterPage.jsx            # New account registration form
        │   └── TodosPage.jsx               # View, add, edit, complete, and delete Todos
        └── assets/
            ├── hero.png                    # Image asset
            ├── react.svg                   # React logo asset
            └── vite.svg                    # Vite logo asset
```

The `todo-api` directory is the Maven module. Runtime code is under `src/main`, while tests and their isolated H2 configuration are under `src/test`. The `todo-web` directory contains the React/Vite frontend and its Nginx container setup. The root `docker-compose.yml` orchestrates the database, API, and frontend. Generated build output, installed dependencies, and local IDE configuration are not shown.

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
- Docker Desktop
- Docker Compose
- Spring Security
- JSON Web Tokens (JWT)
- React
- Vite
- Node.js and npm

### Future Technologies

- Mockito

---

## 📋 API Endpoints

| Method | Endpoint | Description |
|----------|----------|----------|
| POST | /api/todos | Create a Todo |
| GET | /api/todos | Get All Todos |
| GET | /api/todos/{id} | Get Todo by ID |
| PUT | /api/todos/{id} | Update Todo |
| DELETE | /api/todos/{id} | Delete Todo |

### Authentication Endpoints

| Method | Endpoint | Description |
|----------|----------|----------|
| POST | /api/auth/register | Register a user |
| POST | /api/auth/login | Authenticate and receive a JWT |
| POST | /api/auth/logout | Revoke the supplied JWT |

The Todo endpoints require a valid JWT sent in the `Authorization` header as a Bearer token. Registration and login are public.

After logout, the JWT is revoked and stored until it expires. A scheduled cleanup removes expired revoked-token records from the database every hour. Scheduling is enabled with `@EnableScheduling`, and the cleanup task runs with `@Scheduled`.

---

## 🧪 Testing

The project uses JUnit 5 and Maven to run automated tests.

Run the test suite locally from the repository root:

```bash
cd todo-api
./mvnw test
```

Current tests cover application startup and service behavior. Additional repository, controller, and integration tests can be added under `todo-api/src/test/java`.

---

## ⚙️ Continuous Integration and Deployment (CI/CD)

The full-stack GitHub Actions CI/CD workflow runs on every push or pull request targeting `main`.

The workflow is defined in `.github/workflows/ci.yml` and:

- Runs the backend JUnit tests with Java 21 and Maven
- Installs frontend dependencies with Node.js 22 and builds the React production bundle
- On pushes to `main`, publishes the backend and frontend Docker images to GitHub Container Registry (GHCR), but only after both CI jobs pass

The workflow automates testing, building, and publishing version-tagged `latest` images; deployment of those images to a running host is not included. The status badge at the top of this README shows whether the latest workflow run passed or failed.

---

## 🐳 Docker

The full stack has been built, deployed, and tested locally with Docker Desktop on my PC. The root Compose file starts PostgreSQL, the Spring Boot API, and the React frontend served by Nginx. The web app is available at `http://localhost:5173`, the API at `http://localhost:8080`, and PostgreSQL on port `5433`.

Make sure Docker Desktop is installed and running. Run these commands from the repository root:

```bash
# Build the images and start all services in the background
docker compose up --build -d

# Check container status
docker compose ps

# Follow logs from all services
docker compose logs -f
```

Useful day-to-day commands (run from the repository root):

```bash
# Follow logs for an individual service
docker compose logs -f postgres-db
docker compose logs -f todo-app
docker compose logs -f todo-web

# Stop the services without removing their containers
docker compose stop

# Start stopped services again
docker compose start

# Rebuild images and recreate services after code or Dockerfile changes
docker compose up --build -d

# Stop and remove the containers and network (keeps database data)
docker compose down
```

`docker compose down` keeps the PostgreSQL data volume. To permanently delete the database data as well, run this from the repository root:

```bash
docker compose down --volumes
```

Use the volume-deletion command only when you intend to reset the database. Docker Desktop can also be used to view the running containers, images, logs, and volumes.

---

## 🌐 React.js + Vite Web App

The project includes a simple React.js web app built with Vite. It connects to the Spring Boot API to register and log in users, view their Todos, add tasks, mark them complete, and delete them. The frontend calls the API at `http://localhost:8080`, so start the backend and PostgreSQL first.

### Run the full stack with Docker

From the repository root, build and start the database, API, and Nginx frontend:

```bash
docker compose up --build -d
```

Open `http://localhost:5173` to use the web app.

### Run the frontend in Vite development mode

Make sure Docker Desktop and Node.js/npm are installed. To use Vite's development server instead of the Nginx frontend container, open two terminals from the repository root.

In the first terminal, start only PostgreSQL and the API:

```bash
docker compose up --build -d postgres-db todo-app
```

In the second terminal, install the frontend dependencies and start Vite:

```bash
cd todo-web
npm ci
npm run dev
```

Open `http://localhost:5173`. Do not start the Compose `todo-web` service at the same time as Vite; both use port `5173`.

### Other frontend commands

Run these from `todo-web`:

```bash
# Create an optimized production build in dist/
npm run build

# Preview the production build locally (run npm run build first)
npm run preview
```

Stop the Vite server with `Ctrl+C`. To stop the Compose services, run `docker compose down` from the repository root; this leaves the PostgreSQL data volume intact.

---

## 📈 Learning Progress Roadmap

- ✅ Spring Boot Setup
- ✅ CRUD Operations
- ✅ DTO Implementation
- ✅ Exception Handling
- ✅ Layered Architecture
- ✅ JUnit Testing
- ✅ Full-Stack GitHub Actions CI/CD
- ✅ Docker Desktop
- ✅ Spring Security
- ✅ JWT Authentication
- ✅ React.js + Vite Web App

---

## 🎯 Author

Built as part of my Spring Boot learning journey to gain hands-on experience in backend development and prepare for full-stack development with React.js.
