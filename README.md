# Day 10B – Google OAuth + Two-Step Authentication Mini Project

## Project Overview

This project demonstrates the implementation of **Google OAuth2 Login integrated with Two-Step Authentication (2FA)** using Spring Boot and Spring Security.

The application authenticates users using their Google account and then performs an additional verification step before granting access to protected resources.

The objective of this mini assignment is to understand modern authentication mechanisms, OAuth2 workflows, session management, and multi-factor authentication concepts used in enterprise applications.

---

# Objectives

- Understand OAuth2 Authentication
- Integrate Google Login with Spring Boot
- Configure Spring Security
- Implement Two-Step Verification
- Protect application endpoints
- Manage authenticated sessions
- Learn modern authentication flows

---

# Technologies Used

- Java 17
- Spring Boot 4.1.0
- Spring Security
- OAuth2 Client
- Google OAuth API
- Thymeleaf
- Maven
- STS / Eclipse
- HTML
- Session Management

---

# Authentication Flow

```text
User
 │
 ▼
Login Page
 │
 ▼
Google OAuth Login
 │
 ▼
Google Authentication Server
 │
 ▼
OAuth Callback
 │
 ▼
Two-Step Verification Page
 │
 ▼
OTP Verification
 │
 ▼
Protected Welcome Page
```

---

# Project Structure

```text
GoogleOAuthTwoStepAuth

│
├── controller
│      └── AuthController.java
│
├── config
│      └── SecurityConfig.java
│
├── templates
│      ├── login.html
│      ├── two-step.html
│      └── welcome.html
│
├── resources
│      └── application.properties
│
└── GoogleOAuthTwoStepAuthApplication.java
```

---

# Features

### Google OAuth Login

Authenticate users using Google accounts.

---

### OAuth2 Integration

Spring Security OAuth2 Client handles the authorization process automatically.

---

### Two-Step Authentication

After successful Google authentication, users must verify a security code.

---

### Session Based Authentication

User verification status is stored in session attributes.

---

### Protected Routes

Unauthorized users cannot directly access secured pages.

---

# Maven Dependencies

```xml
spring-boot-starter-security

spring-boot-starter-security-oauth2-client

spring-boot-starter-thymeleaf

spring-boot-starter-webmvc

thymeleaf-extras-springsecurity6
```

---

# Security Configuration

```java
http.authorizeHttpRequests(auth ->

auth.requestMatchers("/", "/css/**")
.permitAll()

.anyRequest()
.authenticated()

)

.oauth2Login(

oauth -> oauth.defaultSuccessUrl("/two-step", true)

)

.logout(

logout -> logout.logoutSuccessUrl("/")

);
```

---

# OAuth Configuration

```properties
spring.application.name=GoogleOAuthTwoStepAuth

server.port=8888

spring.security.oauth2.client.registration.google.client-id=

spring.security.oauth2.client.registration.google.client-secret=

spring.security.oauth2.client.registration.google.scope=openid,email,profile
```

---

# Login Page

```text
http://localhost:8888
```

---

# Google Login Endpoint

```text
/oauth2/authorization/google
```

---

# Two Step Verification

Security code generated:

```text
123456
```

---

# Verification Endpoint

```text
/verify?code=123456
```

---

# Success Flow

```text
Login with Google

↓

Redirect to /two-step

↓

Enter Security Code

↓

Verify

↓

Redirect to /welcome

↓

Access Granted
```

---

# Session Handling

Session stores:

```java
otp

twoStepVerified
```

---

# Application URLs

### Home Page

```text
http://localhost:8888
```

---

### Two Step Verification

```text
http://localhost:8888/two-step
```

---

### Welcome Page

```text
http://localhost:8888/welcome
```

---

# Screenshots

Include:

- Login Screen
- Google Account Selection
- Two Step Verification Page
- Successful Login Page
- Access Denied Example

---

# Concepts Learned

### OAuth2

Open standard protocol for authorization.

---

### Authentication

Verifying identity of a user.

---

### Authorization

Granting access to protected resources.

---

### Two Factor Authentication

Adds an additional security layer beyond username/password.

---

### Session Management

Stores user authentication state.

---

### Spring Security

Framework for securing Java applications.

---

### OAuth Client

Application requesting authentication from external providers.

---

# Learning Outcomes

✔ Google OAuth Integration

✔ Spring Security Configuration

✔ OAuth2 Client Setup

✔ Two Step Authentication

✔ Session Management

✔ Protected Endpoints

✔ Thymeleaf Integration

✔ Authentication Workflow

✔ Enterprise Security Concepts

---

# Future Enhancements

- Random OTP Generation

- Email OTP Delivery

- SMS Verification

- JWT Authentication

- Database Persistence

- Role Based Access Control

- Redis Session Storage

- Multi Provider Login

- GitHub OAuth

- Microsoft OAuth

---


# Author

**Md Parvezuddin**

B.Tech CSE




Java Full Stack Developer

Spring Boot | Spring Security | OAuth2 | Kafka | Microservices
