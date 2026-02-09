# 🔐 JWT Authentication with Spring Boot

This project is created to **learn and understand JWT (JSON Web Token) authentication** using **Spring Boot and Spring Security**.

The main goal of this repository is to understand:
- Why JWT is used
- How authentication works without sessions
- How Spring Security integrates with JWT
- How tokens are generated and validated

---

## 🚀 Tech Stack

- Java
- Spring Boot
- Spring Security
- JWT (jjwt)
- Maven
- PostgreSQL / H2 (optional)
- REST APIs

---

## 📌 What is JWT?

JWT (JSON Web Token) is a **stateless authentication mechanism** used to securely transmit information between client and server.

Instead of storing session data on the server, **JWT stores user information inside a token** that is sent with every request.

---

## 🔄 Authentication Flow

1. User sends **username & password** to `/auth/login`
2. Server validates credentials
3. Server generates a **JWT token**
4. Token is returned to client
5. Client sends JWT in **Authorization header**
6. Server validates JWT for every request
