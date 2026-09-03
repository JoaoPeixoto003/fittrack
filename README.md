# 🏋️ FitTrack

> A full-stack fitness tracking application built with **Spring Boot** and **React**, designed to help users manage workouts, training plans, exercises and bodyweight progress.

FitTrack is a personal project focused on building a complete fitness platform while applying modern backend architecture, authentication, REST API design and frontend development.

---

## ✨ Features

### 🔐 Authentication
- User registration and login
- JWT authentication
- Protected API endpoints
- Protected frontend routes
- Secure password hashing with BCrypt

### 🏋️ Workout Tracking
- Create and manage workouts
- Gym workouts with exercises, sets, reps and weight
- Running and cardio activities
- Duration and RPE tracking
- Workout notes
- Paginated workout history

### 📋 Training Plans
- Create training plans
- Add exercises to training plans
- Configure sets and repetition ranges
- User-specific plans

### 💪 Exercise Management
- Exercise catalogue
- Exercise filtering
- Exercise CRUD operations

### ⚖️ Weight Tracking
- Record bodyweight
- Weight history
- Current and previous weight comparison
- Weight progress calculation

### 📊 Performance Dashboard
- Total workouts
- Total training hours
- Workouts completed this week
- Current weight
- Recent workouts
- Weight progress

---

## 🖥️ Preview

The FitTrack frontend uses a dark performance-focused interface with a responsive dashboard.

> Screenshots and live demo coming soon.

---

## 🛠️ Tech Stack

### Backend

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- JWT Authentication
- Bean Validation
- PostgreSQL
- Maven
- Swagger / OpenAPI

### Frontend

- React
- Vite
- React Router
- Axios
- CSS3

### DevOps & Tools

- Git
- GitHub
- Docker *(planned)*
- Postman
- Swagger UI

---

## 🏗️ Architecture

The backend follows a layered architecture:

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
PostgreSQL
```

DTOs are used between the API and application layers to avoid exposing persistence entities directly.

Authentication follows a JWT-based flow:

```text
React
  ↓
POST /auth/login
  ↓
Spring Security
  ↓
JWT
  ↓
React localStorage
  ↓
Authorization: Bearer <token>
  ↓
Protected REST API
```

---

## 📡 Main API Endpoints

| Resource | Endpoint |
|---|---|
| Authentication | `/auth/*` |
| Dashboard | `/api/dashboard` |
| Exercises | `/api/exercises` |
| Training Plans | `/api/training-plans` |
| Workouts | `/api/workouts` |
| Weight | `/api/weight` |

Interactive API documentation is available through **Swagger UI** while the backend is running.

---

## 📁 Project Structure

```text
fittrack/
│
├── frontend/                # React application
│   └── src/
│       ├── api/
│       ├── components/
│       ├── pages/
│       ├── routes/
│       ├── services/
│       ├── styles/
│       └── utils/
│
├── src/
│   └── main/
│       └── java/
│           └── com/joaopeixoto/fittrack/
│               ├── config/
│               ├── controller/
│               ├── dto/
│               ├── entity/
│               ├── exception/
│               ├── repository/
│               ├── security/
│               └── service/
│
└── pom.xml
```

---

## 🚀 Running the Project

### Backend

Requirements:

- Java 21
- PostgreSQL

Run:

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The backend runs on:

```text
http://localhost:8080
```

### Frontend

```bash
cd frontend
npm install
npm run dev
```

The frontend runs on:

```text
http://localhost:5173
```

---

## 🔒 Security

Sensitive configuration such as database credentials and JWT secrets is not committed to the repository.

Environment-specific configuration should be provided locally when running the application.

---

## 🗺️ Roadmap

- [x] REST API
- [x] PostgreSQL persistence
- [x] JWT authentication
- [x] Exercise management
- [x] Training plans
- [x] Gym and cardio workouts
- [x] Weight tracking
- [x] Dashboard statistics
- [x] Global exception handling
- [x] Validation
- [x] Pagination
- [x] Swagger / OpenAPI
- [x] React setup
- [x] Login and registration
- [x] Protected frontend routes
- [x] Performance dashboard
- [ ] Workout management UI
- [ ] Training plan UI
- [ ] Exercise catalogue UI
- [ ] Weight progress UI
- [ ] UI/UX polish
- [ ] Docker
- [ ] Production deployment

---

## 👨‍💻 Author

**João Peixoto**

Software Developer focused on **Java, Spring Boot and Full-Stack Development**.

---

⭐ This project is actively being developed as part of my software engineering portfolio.
