# Smart Campus — Brique 5 : CampusServices

> Groupe 5 · Filière Génie Informatique · 2024–2025

Module covering: **Library** · **Room Reservations** · **Administrative Requests**

---

## Project structure

```
smart-campus-brique5/
├── SmartCompus/          ← Spring Boot backend (Java 17)
├── frontend/             ← React + TypeScript frontend (Vite)
├── docs/                 ← Contract + cahier de charge
├── .gitignore
└── README.md
```

---

## Prerequisites

| Tool | Version |
|------|---------|
| Java | 17+ |
| Maven | 3.9+ (or use ./mvnw) |
| MySQL | 8.0+ |
| Node.js | 18+ |
| npm | 9+ |

---

## Backend setup

```bash
cd SmartCompus

# 1. Create the database (MySQL must be running)
mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS SmartCompus;"

# 2. Update credentials if needed
#    → src/main/resources/application.properties

# 3. Run
./mvnw spring-boot:run
```

Backend runs on **http://localhost:8080**  
Swagger UI: **http://localhost:8080/swagger-ui.html**

---

## Frontend setup

```bash
cd frontend
npm install
npm run dev
```

Frontend runs on **http://localhost:5173**

> While the backend is not ready, swap real service calls for mock data in `src/mocks/`.

---

## API base prefix

```
/api
```

All routes: `/api/users` · `/api/books` · `/api/rooms` · `/api/reservations` · `/api/admin-requests` · `/api/dashboard/overview`

Full contract → `docs/frontend-backend-contract.md`

---

## Git workflow

```bash
# Each member works on a branch
git checkout -b feat/book-borrow-endpoint

# Commit clearly
git commit -m "feat: implement POST /api/books/{id}/borrow"

# Push and open a Pull Request to main
git push origin feat/book-borrow-endpoint
```

Branch naming: `feat/` · `fix/` · `chore/`

---

## Team

| Member | Role |
|--------|------|
| Membre 1 | Backend – Users, Books |
| Membre 2 | Backend – Rooms, Reservations, Admin Requests |
| Membre 3 | Frontend |
