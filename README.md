# Basketball Manager

Production-ready starter for a basketball club management system using Java 21, Spring Boot 3, PostgreSQL, Flyway, JWT security, React, TypeScript, Vite, Material UI, TanStack Query, and Docker Compose.

## Folder Structure

```text
Basketball Manager/
├── docs/
│   └── erd.md
├── frontend/
│   ├── src/
│   │   ├── api/
│   │   ├── components/
│   │   └── pages/
│   ├── Dockerfile
│   ├── nginx.conf
│   ├── package.json
│   └── vite.config.ts
├── src/main/java/com/basketballmanager/
│   ├── attendance/
│   ├── auth/
│   ├── employee/
│   ├── enrollment/
│   ├── payment/
│   ├── shared/
│   ├── student/
│   ├── training/
│   └── BasketballManagerApplication.java
├── src/main/resources/
│   ├── db/migration/V1__initial_schema.sql
│   └── application.yml
├── Dockerfile
├── docker-compose.yml
└── pom.xml
```

## Modules

- Authentication: register, login, JWT, `/api/auth/me`, role-based authorization.
- Students: CRUD, search, pagination, status filter.
- Employees: CRUD, search, pagination.
- Training classes: CRUD, coach assignment, capacity validation.
- Enrollment: add/remove students, list class roster, duplicate and capacity protection.
- Attendance: mark/update attendance, class and student history, statistics.
- Payments: record payments, paginated history, student history, outstanding totals.

## Run With Docker

```bash
docker compose up --build
```

- Frontend: `http://localhost:3000`
- Backend API: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- PostgreSQL: `localhost:5432`

## Local Backend

```bash
mvn spring-boot:run
```

Set these environment variables for non-default database settings:

```bash
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/basketball_manager
SPRING_DATASOURCE_USERNAME=basketball
SPRING_DATASOURCE_PASSWORD=basketball
JWT_SECRET=replace-with-a-strong-512-bit-secret
```

## Local Frontend

```bash
cd frontend
npm install
npm run dev
```

The Vite dev server proxies `/api` to `http://localhost:8080`.

## Database

The PostgreSQL schema, constraints, indexes, and foreign keys are managed by Flyway in `src/main/resources/db/migration/V1__initial_schema.sql`.

The ERD is in `docs/erd.md`.
