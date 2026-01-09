# 🏦 Banking Microservices System

A backend **Banking Microservices Application** built using **Spring Boot**, **Spring Cloud**, and **API Gateway**, demonstrating real-world microservices architecture with centralized security and service discovery.

---

## 🧱 Architecture Overview

Client (Postman)

|

v

API Gateway (JWT Security, Routing)

|

v

| Account Service | Transaction Service |

|

v

Service Registry (Eureka)


---

## 🔧 Tech Stack

- Java 17
- Spring Boot 3.5.x
- Spring Cloud 2025.x
- Spring Cloud Gateway (WebFlux)
- Eureka Service Registry
- Spring Security (JWT)
- Spring Data JPA
- MySQL / H2
- Maven
- Postman

---

## 📦 Microservices

### 1️⃣ Service Registry
- Eureka Server
- Central service discovery

### 2️⃣ Account Service
Handles bank account operations:
- Create account
- Get account by ID
- Get all accounts
- Update account
- Delete account
- Deposit money
- Withdraw money

### 3️⃣ Transaction Service
Handles transactions:
- Deposit transaction
- Withdraw transaction
- Transaction history
- Inter-service communication using RestTemplate

### 4️⃣ API Gateway
- Single entry point
- Routes requests using Eureka
- JWT-based authentication
- Centralized security

---

## 🔐 Security (JWT)

- `/auth/login` → generates JWT token
- All APIs are protected via API Gateway
- Unauthorized requests return `401`

### Login API

POST /auth/login


Body:
```json
{
  "username": "admin",
  "password": "admin123"
}
```
----
🚀 How to Run the Project
---
Step 1: Start Service Registry

Run Eureka Server

Port: 8761

Step 2: Start Account Service

Port: 8081

Step 3: Start Transaction Service

Port: 8082

Step 4: Start API Gateway

Port: 8084

----
🧪 API Testing (via API Gateway)
----
Create Account

POST http://localhost:8084/accounts

{
"accountNumber": "ACC1001",

"customerName": "Devansh Kumar",

"balance": 5000

}

Deposit Transaction

POST http://localhost:8084/transactions/deposit

{

"accountId": 1,

"amount": 1000

}

----
✅ Features Implemented
----
Microservices architecture

Service discovery (Eureka)

API Gateway routing

JWT authentication

Global exception handling

Inter-service communication

End-to-end Postman testing

---
📝 Notes
----

Optional tools like Docker, Feign, Circuit Breaker are intentionally skipped

Project focuses on core microservices concepts

----
👨‍💻 Author
----

Devansh Kumar
Backend Developer | Java | Spring Boot

