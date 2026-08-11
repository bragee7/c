# CampusHire — ER Diagram (Review-I)

The diagram shows the **planned** CampusHire database model (5 entities) and clearly
marks which entities are **implemented in Review-I** (User, Job) versus planned for
later reviews (Company, Application, Resume).

```mermaid
erDiagram
    USERS ||--o{ JOBS : "posts (later: company)" }
    USERS ||--o{ APPLICATIONS : "submits"
    JOBS ||--o{ APPLICATIONS : "receives"
    USERS ||--o{ RESUMES : "owns"

    USERS {
        BIGINT id PK "implemented in Review-I"
        VARCHAR name "a.k.a username"
        VARCHAR email UK
        VARCHAR password "BCrypt hash"
        VARCHAR role "STUDENT / RECRUITER / ADMIN"
    }

    COMPANY {
        BIGINT id PK "planned"
        VARCHAR name
        VARCHAR industry
        VARCHAR website
        VARCHAR location
        BIGINT user_id FK "links to USERS"
    }

    JOBS {
        BIGINT id PK "implemented in Review-I"
        VARCHAR title
        VARCHAR company
        TEXT description
        VARCHAR location
        DECIMAL salary
    }

    APPLICATION {
        BIGINT id PK "planned"
        BIGINT student_id FK
        BIGINT job_id FK
        VARCHAR status "APPLIED / REVIEWING / SELECTED / REJECTED"
        DATETIME applied_at
    }

    RESUME {
        BIGINT id PK "planned"
        BIGINT user_id FK
        VARCHAR file_name
        TEXT file_url
        DATETIME uploaded_at
    }
```

## Notes

- `users.id` is the primary key for all relationships.
- Review-I creates the `users` and `jobs` tables automatically via Hibernate
  (`ddl-auto=update`).
- The `company`, `application`, and `resume` tables are part of the planned model and
  are **not** created by the Review-I backend yet.