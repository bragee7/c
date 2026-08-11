# CampusHire

Smart Campus Internship & Placement Management Platform.

## 1. Project Overview

CampusHire is a full-stack platform for managing campus internship and placement
activities. It centralizes the job-discovery and recruitment workflow for students,
companies/recruiters, and placement administrators.

This repository currently contains the **Review-I MVP** backend, which demonstrates the
end-to-end foundation:

- **Module 1 – User Authentication**: register and login with BCrypt-hashed passwords,
  JWT issuance, and JWT-protected API endpoints.
- **Module 2 – Job Management**: create job postings, list all jobs, and fetch a single
  job by ID, all persisted in MySQL.

## 2. Problem Statement

See [Problem_Statement.md](./Problem_Statement.md). In short: students miss scattered
opportunities and recruiters track candidates with spreadsheets, so CampusHire provides
one centralized, role-based platform for the campus internship/placement workflow.

## 3. Technology Stack

| Layer | Technology |
| --- | --- |
| Backend | Java 17, Spring Boot 3.5, Spring Web |
| Security | Spring Security, JWT (jjwt 0.12.6) |
| Persistence | Spring Data JPA, Hibernate |
| Database | MySQL 8 |
| Build tool | Maven |
| API docs | Springdoc OpenAPI / Swagger UI at `/swagger-ui.html` |
| Testing | JUnit 5 (spring-boot-starter-test) |
| Frontend (skeleton) | React.js + Vite + Axios |

## 4. Project Structure

```text
cap - Copy/                      # project root
├── backend/                     # Spring Boot REST API (Review-I)
│   └── src/main/java/com/campushire
│       ├── controller/          # AuthController, JobController, TestController
│       ├── service/             # UserService, JobService
│       ├── repository/          # UserRepository, JobRepository
│       ├── model/entity/        # User, Job
│       ├── dto/                 # Register/Login request+response DTOs
│       ├── security/            # SecurityConfig, JwtService, JwtAuthenticationFilter
│       └── exception/           # GlobalExceptionHandler + custom exceptions
├── frontend/                    # React skeleton
├── database/                    # schema.sql, seed.sql (planned model)
├── docs/diagrams/               # Architecture, ER, Class/Module diagrams
├── Problem_Statement.md
└── README.md
```

## 5. Prerequisites

- JDK 17+
- Maven 3.9+
- MySQL 8+ running locally on `localhost:3306`
- (Optional) Node.js 20+ for the React frontend skeleton

## 6. How to run the backend locally

```bash
cd backend
mvn clean spring-boot:run
```

The API starts at `http://localhost:8080`.

Swagger UI: `http://localhost:8080/swagger-ui.html`

## 7. Database configuration

1. Create the database (or let Hibernate create/update tables automatically):

   ```sql
   CREATE DATABASE IF NOT EXISTS campushire;
   ```

2. Default credentials in `backend/src/main/resources/application.properties`:

   ```text
   spring.datasource.url=jdbc:mysql://localhost:3306/campushire
   spring.datasource.username=root
   spring.datasource.password=bragee.7
   ```

3. Hibernate `ddl-auto=update` creates the `users` and `jobs` tables automatically on
   startup. All values can be overridden with environment variables
   (`DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `JWT_SECRET`, `JWT_EXPIRATION`) — see
   `.env.example`.

## 8. Authentication API endpoints

| Method | Path | Auth | Description |
| --- | --- | --- | --- |
| GET | `/api/auth/test` | public | Health check |
| POST | `/api/auth/register` | public | Register a user (BCrypt hash stored) |
| POST | `/api/auth/login` | public | Login, returns a JWT |
| GET | `/api/test/protected` | JWT | Returns success if a valid token is sent |
| GET | `/api/test/user` | JWT + `ROLE_USER` | Role-protected example |
| GET | `/api/test/recruiter` | JWT + `ROLE_RECRUITER` | Role-protected example |
| GET | `/api/test/admin` | JWT + `ROLE_ADMIN` | Role-protected example |

## 9. Job API endpoints

| Method | Path | Auth | Description |
| --- | --- | --- | --- |
| POST | `/api/jobs` | JWT required | Create a job posting |
| GET | `/api/jobs` | public | List all jobs |
| GET | `/api/jobs/{id}` | public | Fetch one job by ID |

## 10. Example API requests

### Register

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d "{\"username\":\"recruiter1\",\"email\":\"recruiter1@test.com\",\"password\":\"Test@12345\",\"role\":\"RECRUITER\"}"
```

### Login (returns a JWT in the `token` field)

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d "{\"email\":\"recruiter1@test.com\",\"password\":\"Test@12345\"}"
```

### Create a job (requires the JWT)

```bash
curl -X POST http://localhost:8080/api/jobs \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <JWT>" \
  -d "{\"title\":\"Java Developer\",\"company\":\"CampusHire\",\"description\":\"Spring Boot Developer\",\"location\":\"Coimbatore\",\"salary\":50000}"
```

### List all jobs

```bash
curl http://localhost:8080/api/jobs
```

### Fetch one job by ID

```bash
curl http://localhost:8080/api/jobs/1
```

## 11. How to test the Review-I MVP

1. Start the backend (`mvn spring-boot:run`).
2. `GET /api/auth/test` → `Auth API is working`.
3. Register a user (see example above) → HTTP 201.
4. Verify the user is in MySQL and the password column holds a BCrypt hash
   (`SELECT id, email, password, role FROM users;`).
5. Login → HTTP 200 with a `token`.
6. Call `GET /api/test/protected` with `Authorization: Bearer <token>` → success.
7. Call `POST /api/jobs` with the token → HTTP 201; confirm the row in MySQL
   (`SELECT * FROM jobs;`).
8. `GET /api/jobs` and `GET /api/jobs/{id}` → the created job is returned.

## Status

Review-I MVP – User Authentication (JWT) and Job Management modules implemented.

## Changelog

See [CHANGELOG.md](./CHANGELOG.md).