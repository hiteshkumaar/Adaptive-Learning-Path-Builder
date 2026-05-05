# Adaptive Learning Path Builder

A full-stack application for building adaptive learning paths. This project consists of an Angular frontend and a Spring Boot backend.

## Project Structure

- `frontend-angular/`: Angular 17+ application for the drag-and-drop builder UI.
- `backend-springboot/`: Spring Boot application providing the REST API for components and learning paths.
- `contracts/`: Shared JSON Schema and example files for API consistency.

## Screenshots

### Builder Interface
![Builder UI](docs/screenshots/app_screenshot.png)

### API Response
![API JSON](docs/screenshots/api_screenshot.png)

## Getting Started

### Prerequisites

- Node.js (v18+)
- Java JDK (v17+)
- Maven (or use a Java IDE with Maven support)

### Backend Setup

1. Navigate to the backend directory:
   ```bash
   cd backend-springboot
   ```
2. Build and run the application:
   ```bash
   mvn spring-boot:run
   ```
   The API will be available at `http://localhost:8080`.

### Frontend Setup

1. Navigate to the frontend directory:
   ```bash
   cd frontend-angular
   ```
2. Install dependencies:
   ```bash
   npm install
   ```
3. Run the development server:
   ```bash
   npm start
   ```
   Open `http://localhost:4200` in your browser.

## Verification Steps

1. **Backend Verification**:
   - Visit `http://localhost:8080/api/components` to see the list of available content.
   - Visit `http://localhost:8080/api/learning-paths` to see saved paths.

2. **Frontend Verification**:
   - Ensure the sidebar loads components from the backend.
   - Try dragging components onto the canvas.
   - Click "Save Draft" and verify the POST request in the Network tab.

## Design Decisions

- **Node/Edge Architecture**: Uses a graph-based model to represent complex conditional branching.
- **Adaptive Rules**: Supports conditional routing based on performance metrics (score, time spent).
- **Proxy Configuration**: The frontend is pre-configured to proxy `/api` requests to the backend on port 8080.
