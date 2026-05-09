# 🚀 Job Finder Platform (Spring Boot)

A scalable **Job Finder system** built with Spring Boot that connects **job seekers** and **companies** through a secure, role-based platform.

The system supports authentication, authorization, OTP verification, and JWT-based stateless security with Redis caching.

---

# 📌 Features

## 👤 User Roles
- 👨‍💼 Job Seeker
- 🏢 Company
- 🔐 Admin

## 🔐 Authentication & Security
- JWT Access Token
- Refresh Token (Redis)
- OTP Email Verification
- Role-Based Access Control (RBAC)
- Spring Security integration

## 📧 OTP System
- Email-based OTP verification
- OTP stored in Redis (no database storage)
- Expiry-based OTP validation

## ⚡ Backend Features
- RESTful API architecture
- UUID-based user identity
- MySQL database
- Redis caching system
- Clean layered architecture

---

# 🧱 Tech Stack

- Java 21
- Spring Boot 3+
- Spring Security
- JWT (jjwt)
- MySQL
- Redis
- Spring Mail Sender
- Maven

---


---

# 🔐 Authentication Flow

```

Register (Seeker/Company)
↓
Send OTP (Email)
↓
Verify OTP (Redis)
↓
Enable Account
↓
Login
↓
Generate JWT Access Token + Refresh Token
↓
Access Protected APIs

```
---

# API Overview

| Method | Endpoint               | Description   |
| ------ | ---------------------- | ------------- |
| POST   | `/api/auth/register`   | Register user |
| POST   | `/api/auth/verify-otp` | Verify OTP    |
| POST   | `/api/auth/login`      | Login user    |
| POST   | `/api/auth/refresh`    | Refresh token |
| POST   | `/api/auth/logout`     | Logout        |

---
# Seeker endpoints

| Method | Endpoint              | Description        |
| ------ | --------------------- | ------------------ |
| GET    | `/api/seeker/profile` | Get seeker profile |

---