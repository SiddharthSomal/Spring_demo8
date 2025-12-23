
# Spring_demo8 — JWT Authentication & Authorization with Spring Security

Spring_demo8 is a **production‑style Spring Boot project** that demonstrates how modern backend systems implement **secure authentication and authorization** using **JWT (JSON Web Tokens)** and **Spring Security**.

This project is intentionally designed to reflect **real‑world enterprise practices**, making it suitable for:
- Learning Spring Security deeply
- Understanding JWT‑based stateless authentication
- Preparing for backend interviews (MNC‑level)
- Using as a starter template for real projects

---

## 🚀 High‑Level Overview

Traditional session‑based authentication does not scale well in distributed systems.  
This project uses **JWT tokens** to implement **stateless authentication**, where:

- No session is stored on the server
- Each request carries its own authentication proof
- APIs remain scalable and secure

The system supports:
- User registration
- Secure login
- Role‑based access control
- JWT access & refresh tokens
- Protected REST APIs

---

## 🧩 Core Concepts Implemented

### 🔐 Authentication
- Username + Password login
- Password hashing using **BCrypt**
- Authentication handled by **AuthenticationManager**

### 🪪 Authorization
- Role‑based access (`ROLE_USER`, `ROLE_ADMIN`)
- Endpoint protection via Spring Security filter chain

### 🧠 JWT Handling
- Access token generation
- Refresh token support
- Token validation & signature verification
- Custom JWT filter (`OncePerRequestFilter`)

### 🏗 Architecture Patterns
- DTO‑based request/response handling
- Service‑layer business logic
- Repository abstraction using Spring Data JPA
- Stateless security configuration

---

## 🛠 Technology Stack

| Layer | Technology |
|------|-----------|
| Language | Java 17 (LTS) |
| Framework | Spring Boot 3 |
| Security | Spring Security 6 |
| Auth | JWT (jjwt library) |
| Database | H2 (in‑memory) |
| ORM | Hibernate / JPA |
| Build Tool | Maven |
| API Testing | Postman |

---

## 📂 Project Structure

```
src/main/java/com/pixel0/Ex12
│
├── auth
│   ├── AuthController.java
│   ├── AuthService.java
│   └── dto
│       ├── LoginRequest.java
│       ├── RegisterRequest.java
│       ├── RefreshTokenRequest.java
│       └── AuthResponse.java
│
├── security
│   ├── SecurityConfig.java
│   ├── JwtAuthenticationFilter.java
│   ├── JwtService.java
│   └── CustomUserDetailsService.java
│
├── user
│   ├── User.java
│   ├── Role.java
│   └── UserRepository.java
│
└── Ex12Application.java
```

Each package has **a single responsibility**, following clean architecture principles.

---

## ⚙️ Prerequisites

Ensure the following are installed:

- ✅ Java 17 (`java -version`)
- ✅ Maven 3.8+ (`mvn -version`)
- ✅ Git
- ✅ Postman (for API testing)

---

## 🔽 Clone & Setup

```bash
git clone https://github.com/SiddharthSomal/Spring_demo8.git
cd Spring_demo8
```

---

## 🔐 JWT Secret Key Setup (IMPORTANT)

JWT requires a **Base64‑encoded secret key**.

### Generate Secret Key
```bash
openssl rand -base64 32
```

### application.properties
```properties
jwt.secret=PASTE_BASE64_SECRET_HERE
jwt.access-token-expiration-ms=900000
jwt.refresh-token-expiration-ms=86400000
```

> ⚠️ Never commit secrets to GitHub in real projects

---

## ▶️ Build & Run

### Build Project
```bash
mvn clean install
```

### Run Application
```bash
mvn spring-boot:run
```

Application starts at:
```
http://localhost:8080
```

---

## 📡 API Documentation

### 🟢 Register User
**POST** `/api/auth/register`

```json
{
  "username": "user1",
  "password": "password123"
}
```

---

### 🔵 Login User
**POST** `/api/auth/login`

```json
{
  "username": "user1",
  "password": "password123"
}
```

Response:
```json
{
  "accessToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "refreshToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "tokenType": "Bearer"
}
```

---

### 🟡 Refresh Token
**POST** `/api/auth/refresh`

```json
{
  "refreshToken": "<refresh_token>"
}
```

---

### 🔒 Access Protected Endpoint
**GET** `/api/admin/hello`

Headers:
```
Authorization: Bearer <accessToken>
```

If user does not have `ROLE_ADMIN`, response will be:
```
403 Forbidden
```

---

## 🧪 H2 Database Console

```
http://localhost:8080/h2-console
```

JDBC URL:
```
jdbc:h2:mem:testdb
```

---

## 🧠 Why This Project Matters

This project demonstrates:
- Real JWT authentication flow
- How Spring Security filters work internally
- Why stateless auth is preferred in microservices
- How enterprise APIs are secured

This is **resume‑ready** and **interview‑friendly**.

---

## 🧪 Common Errors Explained

### 403 Forbidden
✔ Missing or invalid JWT  
✔ Role mismatch  
✔ Authorization header missing  

### JWT Decoding Error
✔ Secret key not Base64 encoded  
✔ Token tampered  

---

## 📦 Packaging

### Create JAR
```bash
mvn clean package
```

### Run JAR
```bash
java -jar target/Ex12-0.0.1-SNAPSHOT.jar
```

---

## 🚀 Future Improvements

- Docker support
- PostgreSQL integration
- OAuth2 login
- Role management APIs
- Token revocation

---

## 👨‍💻 Author

**Siddharth Suman**  
Computer Engineering | Spring Boot | Backend Development  

---

## 📄 License

This project is open‑source and free to use for learning and development.
