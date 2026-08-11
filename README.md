# 🍎 FruitGuard Backend

Backend service for **FruitGuard**, an AI-assisted fruit health analysis platform.

FruitGuard allows users to analyze fruit images through a connected machine-learning service, receive disease/health predictions, generate treatment guidance, and maintain analysis history for authenticated users.

This repository contains the **Spring Boot backend** responsible for authentication, user management, detection history, API security, persistence, and backend integration points used by the FruitGuard frontend.

## ✨ Key Features

- 🔐 JWT-based user authentication
- 👤 User registration and login
- 🛡️ Stateless Spring Security configuration
- 🍊 Fruit detection/history management
- 🧠 Integration with external ML/prediction services
- 💊 Treatment-plan API integration
- 🗄️ JPA/Hibernate persistence
- ⚡ HikariCP connection pooling
- 🧩 DTO-based API design
- 🚨 Centralized exception handling
- 🧪 Spring Boot application-context testing
- 📦 Maven build and Maven Wrapper support
- 💾 H2 file-based database for development

## 🏗️ Architecture

```text
                    ┌──────────────────────┐
                    │     FruitGuard UI    │
                    │   Next.js / React    │
                    └──────────┬───────────┘
                               │
                               │ REST / HTTP
                               ▼
                    ┌──────────────────────┐
                    │   Spring Boot API    │
                    │      Backend         │
                    ├──────────────────────┤
                    │ Authentication       │
                    │ JWT Security         │
                    │ User Management      │
                    │ Detection History    │
                    │ Treatment API        │
                    └───────┬───────┬──────┘
                            │       │
                    ┌───────▼───┐   │
                    │    H2     │   │
                    │ Database  │   │
                    └───────────┘   │
                                    │
                            ┌───────▼────────┐
                            │ ML / Treatment │
                            │ Services       │
                            └────────────────┘
```

The backend follows a layered architecture:

```text
HTTP Request
     │
     ▼
Controller
     │
     ▼
Service
     │
     ▼
Repository
     │
     ▼
JPA / Hibernate
     │
     ▼
Database
```

Protected requests additionally pass through Spring Security and the JWT authentication filter.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Application language |
| Spring Boot 4.1.0 | Backend framework |
| Spring Security | Authentication and API security |
| Spring Data JPA | Persistence abstraction |
| Hibernate ORM | JPA implementation |
| H2 2.4.x | Development database |
| HikariCP | JDBC connection pooling |
| Maven | Build and dependency management |
| JWT | Stateless authentication |
| JUnit / Spring Test | Testing |

## 📂 Project Structure

```text
FruitGuard_Backend/
│
├── .mvn/
│   └── wrapper/
│
├── src/
│   ├── main/
│   │   ├── java/com/fruitguard/
│   │   │
│   │   ├── FruitguardBackendApplication.java
│   │   │
│   │   ├── controller/
│   │   │   ├── ApiExceptionHandler.java
│   │   │   ├── AuthController.java
│   │   │   └── DetectionController.java
│   │   │
│   │   ├── dto/
│   │   │   ├── AuthDtos.java
│   │   │   └── DetectionDtos.java
│   │   │
│   │   ├── entity/
│   │   │   ├── Detection.java
│   │   │   └── User.java
│   │   │
│   │   ├── repository/
│   │   │   ├── DetectionRepository.java
│   │   │   └── UserRepository.java
│   │   │
│   │   ├── security/
│   │   │   ├── JwtAuthenticationFilter.java
│   │   │   ├── JwtService.java
│   │   │   └── SecurityConfig.java
│   │   │
│   │   └── service/
│   │       ├── AuthService.java
│   │       └── DetectionService.java
│   │
│   └── test/java/com/fruitguard/
│       └── FruitguardBackendApplicationTests.java
│
├── src/main/resources/
│   └── application.properties
│
├── mvnw
├── mvnw.cmd
├── pom.xml
├── .gitignore
└── README.md
```

## 🔐 Authentication

FruitGuard uses JWT-based authentication.

### Registration

```text
Client
  │
  │ Signup
  ▼
AuthController
  │
  ▼
AuthService
  │
  ├── Validate input
  ├── Securely encode password
  ├── Create User
  ├── Save User
  └── Generate JWT
          │
          ▼
        Client
```

### Login

```text
Client
  │
  │ Credentials
  ▼
AuthController
  │
  ▼
AuthService
  │
  ├── Find user
  ├── Verify credentials
  └── Generate JWT
          │
          ▼
        Client
```

Authenticated requests use:

```http
Authorization: Bearer <JWT>
```

The main security components are:

```text
SecurityConfig
JwtService
JwtAuthenticationFilter
```

## 🧩 JWT Request Flow

```text
HTTP Request
     │
     ▼
JwtAuthenticationFilter
     │
     ├── Extract Bearer token
     ├── Validate token
     └── Authenticate request
              │
              ▼
       Spring Security Context
              │
              ▼
          Controller
```

JWT authentication keeps the API stateless and avoids maintaining a traditional server-side session for every authenticated request.

## 🍎 Fruit Analysis Flow

The frontend lets a user select a fruit image and sends it to the connected FastAPI prediction service.

```text
User
 │
 │ Fruit image
 ▼
FruitGuard Frontend
 │
 ▼
FastAPI / ML Prediction Service
 │
 ▼
Prediction Result
 │
 ├── Disease / health result
 ├── Severity
 ├── Diseased area
 ├── Treatment recommendation
 └── Highlighted image
```

The backend complements this flow by handling authenticated history and treatment-related application operations.

## 💊 Treatment Flow

The frontend currently requests a treatment plan through:

```http
POST /api/treatment
```

The request can contain:

```json
{
  "result": "Detected result",
  "severity": "Severity level",
  "diseased_area_pct": 35.5,
  "treatment": "Initial recommendation"
}
```

After a successful treatment response, authenticated users can save the completed analysis to FruitGuard history.

```text
Prediction Result
       │
       ▼
POST /api/treatment
       │
       ▼
Treatment Plan
       │
       ▼
Authenticated?
   ┌───┴────┐
  Yes       No
   │         │
   ▼         ▼
Save      Do not save
History   as user history
```

## 📚 Detection History

The backend contains:

```text
Detection
DetectionRepository
DetectionService
DetectionController
DetectionDtos
```

A completed authenticated analysis can contain information such as:

- Prediction/result
- Severity
- Diseased area percentage
- Treatment recommendation
- Generated treatment plan

Guest scans are not stored as authenticated user history.

## 🗄️ Database

The current development database is **H2**.

The configured JDBC URL is:

```text
jdbc:h2:file:./data/fruitguarddb
```

The persistence stack is:

```text
Spring Data JPA
       │
       ▼
Hibernate
       │
       ▼
H2
```

The local database is stored in:

```text
data/
```

This directory is intentionally ignored by Git because local database files should not be committed.

```gitignore
data/
*.db
*.mv.db
*.trace.db
*.lock.db
```

For production deployment, a server-based relational database such as MySQL or PostgreSQL would generally be more appropriate.

## ⚙️ Configuration

Application configuration is located at:

```text
src/main/resources/application.properties
```

Configuration areas include:

- Server settings
- Datasource settings
- JPA/Hibernate settings
- JWT configuration
- External-service configuration

Do not commit:

- Database passwords
- JWT secrets
- API keys
- Private credentials

Use environment variables or secure deployment configuration for production secrets.

## 📋 Prerequisites

### Java 21

Check:

```bash
java -version
```

The current project is compiled for Java 21.

### Maven

The repository includes the Maven Wrapper, so Maven does not necessarily need to be installed globally.

Check:

```bash
mvn -version
```

## 🚀 Getting Started

### 1. Clone

```bash
git clone https://github.com/nachiket-tonge/FruitGuard_Backend.git
cd FruitGuard_Backend
```

### 2. Configure

Open:

```text
src/main/resources/application.properties
```

Set the required local configuration and external service values.

### 3. Build

Using Maven:

```bash
mvn clean install
```

Or Linux/macOS:

```bash
./mvnw clean install
```

Windows:

```cmd
mvnw.cmd clean install
```

## ▶️ Running the Application

```bash
mvn spring-boot:run
```

or:

```bash
./mvnw spring-boot:run
```

The default Spring Boot port is normally:

```text
http://localhost:8080
```

The actual port is controlled by the application configuration.

## 🧪 Testing

Run tests:

```bash
mvn test
```

Run the complete build:

```bash
mvn clean install
```

The repository includes:

```text
FruitguardBackendApplicationTests
```

which verifies that the Spring application context can load.

## 🔌 API Organization

The backend currently organizes its APIs around:

| Component | Responsibility |
|---|---|
| `AuthController` | Authentication |
| `DetectionController` | Detection/history operations |
| `ApiExceptionHandler` | Centralized exception handling |

DTOs:

```text
AuthDtos.java
DetectionDtos.java
```

Services:

```text
AuthService.java
DetectionService.java
```

Repositories:

```text
UserRepository.java
DetectionRepository.java
```

The exact endpoint contracts should be treated as defined by the current controller implementations and DTOs.

## 🧱 Layer Responsibilities

### Controller

Handles:

- HTTP requests
- Request parameters/body
- HTTP responses
- Delegation to services

### Service

Contains:

- Business logic
- Validation/orchestration
- Authentication logic
- Detection-history logic

### Repository

Handles database interaction through Spring Data JPA.

### Entity

Represents persistent data:

```text
User
Detection
```

### DTO

Defines API request/response data without coupling external clients directly to JPA entities.

### Security

Handles:

- JWT creation/validation
- Request authentication
- Security filter chain
- Protected endpoints

## 🛡️ Security Practices

FruitGuard uses:

- JWT authentication
- Stateless request authentication
- Secure password handling
- Spring Security
- DTO-based API contracts
- Centralized exception handling

Production deployments should additionally use:

- HTTPS
- Strong JWT secrets/keys
- Environment-based secrets
- Rate limiting for authentication endpoints
- CORS restrictions
- Database credentials stored outside source control
- Proper logging and monitoring

## 🐛 Troubleshooting

### H2: "The database has been closed"

If the local H2 database becomes corrupted, errors may look like:

```text
The database has been closed
```

or:

```text
MVStoreException
```

For the development database only, stop the application and remove:

```bash
rm -rf data
```

Then rebuild:

```bash
mvn clean install
```

⚠️ This deletes the local H2 database and all local development data.

Do not do this to a production database.

### Maven test failure

If compilation succeeds but tests fail, inspect the first meaningful:

```text
Caused by:
```

in the stack trace.

The final:

```text
BUILD FAILURE
```

line is often only the consequence of an earlier configuration/database/application error.

## 📦 Git Hygiene

The repository ignores generated and machine-specific files:

```text
target/
data/
.idea/
*.db
*.mv.db
*.log
```

Tracked project files include the Maven Wrapper, `pom.xml`, source code, resources, and tests.

Do not commit:

```text
.env
API keys
JWT secrets
database passwords
local H2 database files
IDE metadata
build output
```

## 🔄 End-to-End Application Flow

```text
                    ┌───────────────┐
                    │     User      │
                    └───────┬───────┘
                            │
                            ▼
                    ┌───────────────┐
                    │    Frontend   │
                    └───────┬───────┘
                            │
                     Signup / Login
                            │
                            ▼
                    ┌───────────────┐
                    │ Spring Boot   │
                    │ Authentication│
                    └───────┬───────┘
                            │
                           JWT
                            │
                            ▼
                    ┌───────────────┐
                    │    Frontend   │
                    └───────┬───────┘
                            │
                       Fruit Image
                            │
                            ▼
                    ┌───────────────┐
                    │ FastAPI / ML  │
                    │ Prediction    │
                    └───────┬───────┘
                            │
                     Prediction Result
                            │
                            ▼
                    ┌───────────────┐
                    │ Treatment API │
                    └───────┬───────┘
                            │
                     Treatment Plan
                            │
                            ▼
                    ┌───────────────┐
                    │ Detection API │
                    └───────┬───────┘
                            │
                            ▼
                    ┌───────────────┐
                    │      H2       │
                    │   Database    │
                    └───────────────┘
```

## 📈 Future Improvements

Possible production-oriented improvements:

- Replace H2 with MySQL/PostgreSQL
- Add Flyway/Liquibase migrations
- Add comprehensive unit and integration tests
- Add authentication integration tests
- Add refresh tokens
- Improve JWT key management
- Add OpenAPI/Swagger documentation
- Add structured logging
- Add rate limiting
- Add Docker support
- Add CI/CD
- Add health checks and monitoring
- Add production profiles
- Add API versioning
- Add pagination for detection history

## 🧠 What This Project Demonstrates

FruitGuard demonstrates practical backend engineering concepts:

- REST API development
- Spring Boot architecture
- Dependency Injection
- Spring Data JPA
- Hibernate ORM
- Relational persistence
- JWT authentication
- Spring Security filters
- DTO-based API design
- Layered architecture
- Exception handling
- External-service integration
- Maven project management
- Automated Spring application-context testing
- Git/GitHub workflow

## 📌 Current Project Status

The backend foundation is implemented and pushed to GitHub.

Current backend modules include:

- Authentication
- JWT security
- User persistence
- Detection persistence
- Detection history service/controller
- DTOs
- Centralized exception handling
- H2 development database
- Maven Wrapper
- Spring Boot application-context test

The backend is designed to serve as the application and persistence layer of the larger FruitGuard AI platform.

## 📄 License

Add the project's chosen open-source license here before public distribution.

For example:

```text
MIT License
```

if the project is intended to use MIT.

---

## 🙌 Acknowledgements

FruitGuard combines modern web development, Spring Boot backend engineering, JWT-based security, image analysis, machine-learning inference, treatment guidance, and persistent user history.

The Spring Boot backend provides the secure application layer connecting authenticated users, stored analysis results, and the AI-powered services used by FruitGuard.
