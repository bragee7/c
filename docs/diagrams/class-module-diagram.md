# CampusHire — Class / Module Diagram (Review-I)

The diagram shows the actual classes implemented in the Review-I backend under
`com.campushire`.

```mermaid
classDiagram
    direction TB

    class User {
        Long id
        String name
        String email
        String password
        String role
    }

    class UserRepository {
        findByEmail(email) Optional~User~
        existsByEmail(email) boolean
    }

    class UserService {
        register(user) User
        findByEmail(email) Optional~User~
    }

    class AuthController {
        register(RegisterRequest) ResponseEntity~RegisterResponse~
        login(LoginRequest) ResponseEntity~LoginResponse~
        test() String
    }

    class RegisterRequest {
        String username
        String email
        String password
        String role
    }

    class RegisterResponse {
        Long id
        String username
        String email
        String role
    }

    class LoginRequest {
        String email
        String password
    }

    class LoginResponse {
        String token
        String email
        String username
        String role
    }

    class JwtService {
        generateToken(email, role) String
        validateToken(token) Claims
    }

    class JwtAuthenticationFilter {
        doFilterInternal(request, response, chain)
    }

    class SecurityConfig {
        securityFilterChain(http) SecurityFilterChain
        passwordEncoder() PasswordEncoder
    }

    class Job {
        Long id
        String title
        String company
        String description
        String location
        BigDecimal salary
    }

    class JobRepository

    class JobService {
        createJob(job) Job
        getAllJobs() List~Job~
        getJobById(id) Job
    }

    class JobController {
        createJob(Job) ResponseEntity~Job~
        getAllJobs() List~Job~
        getJobById(id) Job
    }

    AuthController --> UserService
    AuthController --> JwtService
    AuthController --> RegisterRequest
    AuthController --> RegisterResponse
    AuthController --> LoginRequest
    AuthController --> LoginResponse
    UserService --> UserRepository
    UserService --> User
    UserRepository --> User
    SecurityConfig --> JwtAuthenticationFilter
    JwtAuthenticationFilter --> JwtService
    JobController --> JobService
    JobService --> JobRepository
    JobService --> Job
    JobRepository --> Job
```

## Layering

- `controller` — Spring REST controllers (`AuthController`, `JobController`,
  `TestController`).
- `service` — business logic (`UserService`, `JobService`).
- `repository` — Spring Data JPA repositories (`UserRepository`, `JobRepository`).
- `model.entity` — JPA entities (`User`, `Job`).
- `dto` — request/response objects used by the auth API.
- `security` — `SecurityConfig`, `JwtService`, `JwtAuthenticationFilter`.
- `exception` — `EmailAlreadyExistsException`, `JobNotFoundException`,
  `GlobalExceptionHandler`.