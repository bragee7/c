# Changelog

## [0.2.0] - Review-I (current)

### Added
- Job Management module: `Job` entity, `JobRepository`, `JobService`, `JobController`.
- Public job listing (`GET /api/jobs`, `GET /api/jobs/{id}`); authenticated job
  creation (`POST /api/jobs`).
- Register/Login request and response DTOs.
- JWT role claim mapped to Spring Security authorities.
- Global exception handling (409 duplicate email, 404 job not found, 400 validation).
- Review-I documentation: Problem Statement, Architecture / ER / Class-Module diagrams
  (Mermaid), README v1.

### Fixed
- `POST /api/auth/register` returning HTTP 403: removed the double registration of the
  JWT filter bean (it is now constructed inside `SecurityConfig` only), made the JWT
  secret a single config-driven source of truth in `JwtService`, and defaulted the
  missing `role` to `STUDENT`. Registration is publicly accessible, login is public, and
  job creation requires a valid JWT.
- Login now returns a JSON body with the token instead of a plain text token, and
  returns HTTP 401 for invalid credentials.

## [0.1.0] - Initial project skeleton

### Added
- Initial CampusHire project structure.
- Problem statement.
- Architecture and database design folders.
- Spring Boot backend skeleton.
- React frontend skeleton.
- MySQL database scripts.
- Environment variable template.