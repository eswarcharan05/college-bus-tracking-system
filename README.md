# 🚍 College Bus Tracking System (Backend)

A **Spring Boot backend application** that provides **real-time college bus tracking** using secure REST APIs and JWT-based authentication.  
Built to solve a real campus transportation problem by eliminating manual coordination between students and drivers.

---

## ✨ Features
- JWT Authentication & Role-Based Authorization
- Real-Time Bus Location Updates
- Bus Location History Tracking
- Secure REST APIs
- PostgreSQL Database Integration
- Clean Layered Architecture (Controller, Service, Repository)

---

## 🛠 Tech Stack
- Java 21
- Spring Boot 3.2
- Spring Security (JWT)
- Spring Data JPA
- PostgreSQL
- Maven

---

## 📌 API Endpoints

### Authentication
- `POST /api/auth/register`
- `POST /api/auth/login`

### Bus Management
- `POST /api/buses`
- `GET /api/buses`

### Location Tracking
- `POST /api/location/update`
- `GET /api/buses/{busId}/location`
- `GET /api/buses/{busId}/location/history`

---

## 🔐 Security
- JWT-based authentication
- Role-based access control (ADMIN, DRIVER, STUDENT)
- Stateless session management

---

## ▶️ How to Run Locally

```bash
git clone https://github.com/eswarcharan05/college-bus-tracking-system.git
cd college-bus-tracking-system
./mvnw spring-boot:run

