# Department Gradebook

University coursework project: an electronic gradebook for managing department teachers, students, groups, courses, and grades.

## Stack

- Backend: Java 25, Spring Boot 4, Spring Security (JWT), JPA, PostgreSQL, MapStruct, Lombok
- Frontend: Vue 3, TypeScript, Vite, Pinia
- 3-layer architecture (PL / BLL / DAL) with Repository and Unit of Work patterns
- Unit tests for auth, grades, groups, and security rules

## What it does

- Roles: Admin, Manager, Teacher, Student, Guest (registration always creates `GUEST`).
- Admin endpoints: `GET /api/users` and `PUT /api/users/{id}/role`.
- Public department page.
- CRUD for teachers, students, groups, and subjects.
- Teachers manage their own grades (1-100 with comments); students view theirs at `/grades/my`.

## Run locally

1. Start PostgreSQL on port `5434` with database `kafedra` (`postgres` / `postgres`).
2. Set env vars:
   - `JWT_SECRET` (e.g. `openssl rand -base64 32`)
   - `ADMIN_EMAIL` and `ADMIN_PASSWORD` (optional, seeds the first admin)
3. Backend: `gradle bootRun` (or run from IntelliJ IDEA).
4. Frontend:
   ```bash
   cd frontend
   npm install
   npm run dev
