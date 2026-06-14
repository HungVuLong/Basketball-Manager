# Basketball Manager ERD

```mermaid
erDiagram
    USERS {
        bigint id PK
        varchar username UK
        varchar password
        varchar email UK
        varchar role
        timestamptz created_at
    }

    STUDENTS {
        bigint id PK
        varchar code UK
        varchar full_name
        date date_of_birth
        varchar gender
        varchar phone
        text address
        numeric height
        numeric weight
        date join_date
        varchar status
    }

    EMPLOYEES {
        bigint id PK
        varchar employee_code UK
        varchar full_name
        varchar role
        varchar phone
        varchar email UK
        date hire_date
        numeric salary
    }

    TRAINING_CLASSES {
        bigint id PK
        varchar class_code UK
        varchar class_name
        bigint coach_id FK
        integer max_students
        varchar level
    }

    CLASS_STUDENTS {
        bigint id PK
        bigint class_id FK
        bigint student_id FK
        timestamptz joined_at
    }

    ATTENDANCE {
        bigint id PK
        bigint student_id FK
        bigint class_id FK
        date attendance_date
        varchar status
    }

    PAYMENTS {
        bigint id PK
        bigint student_id FK
        numeric amount
        date payment_date
        varchar status
    }

    EMPLOYEES ||--o{ TRAINING_CLASSES : coaches
    TRAINING_CLASSES ||--o{ CLASS_STUDENTS : contains
    STUDENTS ||--o{ CLASS_STUDENTS : enrolls
    TRAINING_CLASSES ||--o{ ATTENDANCE : records
    STUDENTS ||--o{ ATTENDANCE : attends
    STUDENTS ||--o{ PAYMENTS : pays
```
