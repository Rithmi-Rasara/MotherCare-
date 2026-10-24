# MotherCarePlus - Spring Boot REST API Backend

A complete, enterprise-grade Spring Boot 3 REST API backend developed for the **MotherCarePlus** maternity and child healthcare system.

---

## 🚀 Quick Start

### 1. Requirements
- **Java 17 or higher** (JDK 23 verified)
- **MySQL Database** running (e.g. WAMP MySQL on port `3308` or default `3306`)

### 2. Run the Application
You can run the application directly using the helper script:
```cmd
run.bat
```
Or with Maven wrapper:
```cmd
.\mvnw spring-boot:run
```
Or directly with the built JAR:
```cmd
java -jar target\mothercare-api-1.0.0.jar
```

The API will be available at: **`http://localhost:8080`**

---

## ⚙️ Configuration (`src/main/resources/application.properties`)

```properties
server.port=8080
spring.datasource.url=jdbc:mysql://127.0.0.1:3308/mothercare?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
```

---

## 📡 API Endpoints Overview

### 🔐 1. Authentication & Registration (`/api/auth`)
- `POST /api/auth/login` - User login (Mother, Doctor, Midwife, Admin)
- `POST /api/auth/register` - Mother registration

### 👤 2. User Profile & Password (`/api/user`)
- `GET /api/user/{id}` - Fetch user profile details
- `PUT /api/user/{id}` - Update user profile (name, email, phone)
- `POST /api/user/{id}/change-password` - Secure password change with BCrypt

### 🤰 3. Mother Portal (`/api/mothers`)
- `GET /api/mothers/{id}/profile` - Mother profile & details
- `PUT /api/mothers/{id}/profile` - Update profile
- `GET /api/mothers/{id}/dashboard` - Dashboard stats (current week, countdown, appointments, kick counts, weight)
- `GET /api/mothers/{id}/pregnancy` - Current pregnancy details
- `GET /api/mothers/{id}/weight-logs` - Weight history
- `POST /api/mothers/{id}/weight-logs` - Record weight
- `GET /api/mothers/{id}/kick-counter` - Kick counter records
- `POST /api/mothers/{id}/kick-counter` - Record kicks
- `GET /api/mothers/{id}/appointments` - Appointments list
- `POST /api/mothers/{id}/appointments` - Book appointment
- `DELETE /api/mothers/{id}/appointments/{apptId}` - Cancel appointment
- `GET /api/mothers/{id}/vaccinations` - Vaccination records
- `POST /api/mothers/{id}/vaccinations` - Record vaccination
- `PUT /api/mothers/{id}/vaccinations/{vacId}` - Update vaccination
- `GET /api/mothers/{id}/reminders` - Daily medication/visit reminders
- `POST /api/mothers/{id}/reminders` - Add reminder
- `PUT /api/mothers/{id}/reminders/{remId}` - Update reminder
- `GET /api/mothers/{id}/notifications` - Notifications list
- `PUT /api/mothers/{id}/notifications/{notifId}/read` - Mark notification as read
- `GET /api/mothers/{id}/diagnoses` - Diagnoses & clinical notes
- `GET /api/mothers/{id}/prescriptions` - Medical prescriptions & dosages
- `POST /api/mothers/{id}/feedback` - Submit system/care feedback
- `GET /api/mothers/educational-content` - Articles, nutrition guides & exercises
- `GET /api/mothers/doctors` - Available doctors for appointments

### 🩺 4. Doctor Portal (`/api/doctor`)
- `GET /api/doctor/{id}/dashboard` - Doctor dashboard & appointment metrics
- `GET /api/doctor/{id}/appointments` - Doctor's appointments
- `PUT /api/doctor/{id}/appointments/{apptId}/status` - Accept, reject, or complete appointment
- `GET /api/doctor/{id}/patients` - Assigned pregnant patients
- `POST /api/doctor/diagnoses` - Add diagnosis note for a patient
- `GET /api/doctor/diagnoses` - Doctor's recorded diagnoses
- `POST /api/doctor/prescriptions` - Issue prescriptions
- `GET /api/doctor/prescriptions/{diagnosisId}` - Prescriptions for diagnosis

### 👩‍⚕️ 5. Midwife Portal (`/api/midwife`)
- `GET /api/midwife/{id}/dashboard` - Midwife overview
- `GET /api/midwife/{id}/profile` - Midwife profile
- `GET /api/midwife/{id}/assigned-mothers` - Assigned pregnant mothers
- `GET /api/midwife/{id}/home-visits` - Home visits schedule
- `POST /api/midwife/{id}/home-visits` - Schedule or record home visit
- `PUT /api/midwife/{id}/home-visits/{visitId}` - Update visit status and notes
- `GET /api/midwife/all` - List all midwives in the system

### 🛡️ 6. Admin Portal (`/api/admin`)
- `GET /api/admin/dashboard` - System-wide stats (total mothers, doctors, midwives, appointments)
- `GET /api/admin/users` - All system users
- `PUT /api/admin/users/{userId}/status` - Activate / deactivate user account
- `GET /api/admin/doctors` - All doctors
- `GET /api/admin/midwives` - All midwives
- `POST /api/admin/assign-midwife` - Assign midwife to mother
- `GET /api/admin/articles` - All health articles
- `POST /api/admin/articles` - Create health article
- `PUT /api/admin/articles/{id}` - Update health article
- `DELETE /api/admin/articles/{id}` - Delete health article
- `GET /api/admin/exercise` - Exercise guides
- `POST /api/admin/exercise` - Create exercise guide
- `PUT /api/admin/exercise/{id}` - Update exercise guide
- `DELETE /api/admin/exercise/{id}` - Delete exercise guide
- `GET /api/admin/nutrition` - Nutrition guides
- `POST /api/admin/nutrition` - Create nutrition guide
- `PUT /api/admin/nutrition/{id}` - Update nutrition guide
- `DELETE /api/admin/nutrition/{id}` - Delete nutrition guide
- `GET /api/admin/feedback` - Mother feedback & ratings

---

## 🔒 Security
- Passwords are securely hashed with **BCryptPasswordEncoder**.
- Backward compatible with existing plain-text passwords in legacy databases (automatically upgrades on login or password change).
- Standardized REST error format handled globally via `GlobalExceptionHandler`.
