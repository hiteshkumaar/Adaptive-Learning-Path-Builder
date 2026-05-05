# Backend (Spring Boot / Java)

Spring Boot API that matches the JSON contracts in `contracts/`.

## Endpoints

- `GET /api/components` returns the available content sidebar list (seeded from `backend-springboot/src/main/resources/seed/available-content.json`)
- `GET /api/learning-paths` lists saved learning paths
- `GET /api/learning-paths/{id}` fetches a saved learning path
- `POST /api/learning-paths` saves a learning path (creates an `id` when missing)

## Run

From `backend-springboot/`:

- `mvn spring-boot:run`

