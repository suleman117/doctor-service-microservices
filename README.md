# doctor-service-microservices
# 🏥 Doctor Service (Microservices Architecture)

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen?style=for-the-badge)
![Microservices](https://img.shields.io/badge/Architecture-Microservices-purple?style=for-the-badge)
![REST API](https://img.shields.io/badge/API-REST-blue?style=for-the-badge)
![Database](https://img.shields.io/badge/DB-MySQL-yellow?style=for-the-badge)

---

## 📌 Overview

The **Doctor Service** is a Spring Boot microservice that manages doctor-related operations in a healthcare system.

It is part of a **Microservices Architecture** and works together with:
- 🧑‍⚕️ Patient Service
- 🔐 Auth Service (JWT Security)
- 🔗 API Gateway (optional)
- 🔄 Feign Client communication between services

---

## 🚀 Features

- 👨‍⚕️ Add new doctors
- 📋 Get doctor details by ID
- 📑 List all doctors
- ✏️ Update doctor information
- ❌ Delete doctor records
- 🔐 Secure endpoints using JWT (if integrated)
- 🔗 Communication with other services using Feign Client

---

## 🏗️ Architecture Flow

```mermaid
graph TD;
    A[Client / Postman] --> B[API Gateway (Optional)]
    B --> C[Doctor Service]
    B --> D[Auth Service]

    C --> E[Doctor DB]
    C --> F[Feign Client]

    F --> G[Patient Service]
    F --> D[Auth Service]
