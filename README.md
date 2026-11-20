# 🌸 MotherCarePlus - Maternal Health Care & Tracking System

MotherCarePlus is a comprehensive full-stack digital healthcare solution designed for expectant mothers and public health midwives. The system bridges maternal healthcare with modern technology, providing real-time pregnancy tracking, health records, clinic visit scheduling, appointment management, and automated vaccination reminders.

---

## 📱 System Components

1. **Android Mobile Application** (`/MotherCarePlus Mobile Application/MobileApplication`)
   - Native Android application built in Java.
   - Beautiful, modern UI for mothers and midwives.
   - Network layer powered by Retrofit2 & Gson converter.
2. **Spring Boot REST API Backend** (`/MotherCareAPI-SpringBoot`)
   - Spring Boot 3.x RESTful web services.
   - Spring Data JPA with MySQL / embedded H2 database support.
   - Secure authentication, dashboard analytics, and CRUD operations.

---

## ✨ Features

### 🤰 For Mothers
- **User Authentication**: Secure Sign Up & Login with profile management.
- **Dynamic Pregnancy Tracker**: Real-time gestational week counter, estimated delivery date (EDD), and trimester progress bar.
- **Health Records**: View blood pressure, weight changes, fetal heart rate, and blood sugar levels.
- **Appointments & Clinics**: View upcoming clinic schedules and book consultations with assigned midwives.
- **Vaccination & Reminders**: Track maternal immunization schedules (Tetanus Toxoid, etc.) and vital reminders.

### 👩‍⚕️ For Midwives
- **Patient Directory**: Search and monitor registered mothers in the designated health zone.
- **Clinical Visit Recording**: Record antenatal visit observations, fundal height, BP, and clinical advice.
- **Appointment Scheduling**: Manage and confirm clinic dates and hospital referrals.

---

## 🛠️ Technology Stack

| Layer | Technologies |
|---|---|
| **Mobile Client** | Android (Java), XML Layouts, Material Design 3, Retrofit 2, OkHttp 3, Gson |
| **Backend API** | Java 17+, Spring Boot, Spring Web, Spring Data JPA |
| **Database** | MySQL / H2 In-Memory DB |
| **Build Tools** | Gradle (Android), Apache Maven (Spring Boot) |

---

## 🏗️ Project Architecture

