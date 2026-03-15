# Skill Exchange Platform MVP

This repository contains a Spring Boot backend and a Vue 3 frontend.

## Structure
- backend: Spring Boot 3 + MyBatis-Plus + PostgreSQL + Redis + JWT
- frontend: Vue 3 + Element Plus + Pinia + Vue Router
- db: SQL schema and test data

## Run Backend
1. Create database `skill_exchange` in PostgreSQL.
2. Apply schema: `psql -d skill_exchange -f db/schema.sql`
3. (Optional) Load sample data: `psql -d skill_exchange -f db/test_data.sql`
4. Configure `backend/src/main/resources/application.yml` for DB, Redis, and JWT secret.
5. From `backend`, run:
   - `mvn spring-boot:run`

## Run Frontend
1. From `frontend`, install dependencies: `npm install`
2. Run dev server: `npm run dev`

Backend runs at `http://localhost:8080` and frontend at `http://localhost:5173`.

## API
See controllers in `backend/src/main/java/com/skill/exchange/controller`.
