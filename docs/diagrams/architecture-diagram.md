# CampusHire — Architecture Diagram (Review-I)

```mermaid
flowchart TD
    subgraph Client["Frontend / Client"]
        UI["React frontend or HTTP client (curl / Postman)"]
    end

    subgraph SpringBoot["Spring Boot REST API"]
        API["DispatcherServlet + REST Controllers"]
        SEC["Spring Security + JWT"]
        SUB["Controller Layer"]
        SVC["Service Layer"]
        REPO["Repository / JPA (Hibernate)"]
    end

    DB[("MySQL Database")]

    UI -->|"HTTP request (JSON)"| API
    API --> SEC
    SEC -->|"JWT filter validates Bearer token"| SUB
    SUB --> SVC
    SVC --> REPO
    REPO -->|"SQL read / write"| DB
    DB -->|"result set"| REPO
    REPO --> SVC
    SVC --> SUB
    SUB -->|"HTTP response (JSON)"| API
    API --> UI

    classDef layer fill:#eef2ff,stroke:#4f46e5,stroke-width:1px
    classDef data fill:#ecfdf5,stroke:#059669,stroke-width:1px
    class UI,API,SEC,SUB,SVC,REPO layer
    class DB data
```

Flow in words: every request enters Spring Security. Public endpoints
(`/api/auth/**`, `GET /api/jobs`, `GET /api/jobs/{id}`) pass through without a token.
Authenticated endpoints (`POST /api/jobs`, `/api/test/**`) require a valid
`Authorization: Bearer <JWT>` header validated by `JwtAuthenticationFilter`.

## Request / response flow (register → protected call)

1. Client POSTs `{"username","email","password"}` to `/api/auth/register`.
2. Spring Security permits the request (CSRF disabled, `/api/auth/**` public).
3. `AuthController` builds a `User`, `UserService` checks for duplicates and
   BCrypt-hashes the password.
4. `UserRepository` saves the row to MySQL.
5. The client later POSTs `/api/auth/login`; on success `JwtService` issues a JWT.
6. The client calls a protected endpoint with `Authorization: Bearer <JWT>`.
7. `JwtAuthenticationFilter` validates the token and populates the `SecurityContext`.
8. The controller returns the requested data.