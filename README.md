# CareNexa — Smart Healthcare Management & Connected Care Platform

CareNexa is a modern healthcare management platform rebuilt from the original JavaFX Hospital Management System. The final architecture is a Spring Boot + PostgreSQL backend and React + TypeScript frontend, with real authentication, database persistence, WebSocket communication, TCP healthcare alerts and bounded background processing.

## Stack
- Java 21, Spring Boot 3.5, Spring Web, Spring Data JPA/Hibernate
- Spring Security + JWT + BCrypt
- PostgreSQL + Flyway
- STOMP/WebSocket for browser real-time communication
- TCP ServerSocket/SocketClient for internal healthcare alert communication
- ExecutorService / ThreadPoolTaskExecutor / @Async / @Scheduled
- React + TypeScript + Vite + Tailwind dependency + Lucide + Recharts
- Maven and npm

## Requirements
- JDK 21
- Maven 3.9+
- Node.js 22+
- PostgreSQL 16+ (or Docker)

## Local setup
1. Create a PostgreSQL database named `carenexa` and a user/password matching `.env.example`.
2. Copy `.env.example` to `.env` and set a strong `JWT_SECRET`.
3. Backend: `cd backend` then `mvn spring-boot:run`.
4. Frontend: `cd frontend`, `npm install`, then `npm run dev`.
5. Open `http://localhost:5173`.
6. Swagger: `http://localhost:8080/swagger-ui.html`.

Flyway automatically creates the tables and seeds medicines/departments. A startup seed creates fictional demo accounts if the database has no users.

## Demo accounts
- Admin: admin@carenexa.local / Admin@123
- Doctor: doctor@carenexa.local / Doctor@123
- Patient: patient@carenexa.local / Patient@123

Change demo passwords before any non-local deployment.

## Docker
From the project root:
`docker compose up --build`

Frontend: `http://localhost:5173`  | Backend: `http://localhost:8080` | PostgreSQL: `localhost:5432` | TCP alert server: `localhost:9090`

## Main features
Authentication and roles; patient/doctor/admin portals; doctor discovery; appointments with database-backed double-booking protection; medical records; prescriptions; notifications; STOMP chat; emergency alerts; TCP internal alert network; scheduled appointment reminders; audit-ready schema; API validation/error handling; responsive UI; Docker deployment.

## Structure
`backend/` Spring Boot application. `frontend/` React SPA. `docs/` architecture and engineering notes. `docker-compose.yml` runs database/backend/frontend together.

No Git/GitHub workflow or presentation/viva material is required for this project.
