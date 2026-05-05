# Frontend (Angular)

This folder will contain the Angular frontend for the Adaptive Learning Path Builder.

## Contracts / models

- JSON contracts: `frontend-angular/contracts/`
- TypeScript models (generated manually from schema): `frontend-angular/src/app/api/models.ts`

## Run

From `frontend-angular/`:

- `npm install`
- `npm start`

Backend API proxy is configured in `frontend-angular/proxy.conf.json` (expects Spring Boot on `http://localhost:8080`).
