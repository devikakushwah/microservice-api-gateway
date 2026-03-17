API Gateway Microservice with Authentication
Table of Contents

Overview

Features

Technology Stack

Architecture

Endpoints

Authentication

Getting Started

Configuration

Running the Application

Contributing

License

Overview

The API Gateway acts as a single entry point for all client requests in a microservices architecture.
It handles:

Routing requests to the appropriate microservice

Authentication & authorization

Rate limiting and throttling (optional)

Centralized logging and monitoring

This project includes JWT-based authentication to secure access to microservices.

Features

Routing: Directs requests to backend services based on URL patterns.

Authentication: Secures APIs using JWT tokens.

Authorization: Role-based access control for endpoints.

Logging: Tracks requests and responses.

Load Balancing (optional): Can integrate with multiple instances of services.

Technology Stack

Java 17+

Spring Boot 3+

Spring Cloud Gateway

Spring Security

JWT (JSON Web Tokens)

Maven or Gradle

Docker (optional)

Architecture
Client --> API Gateway --> Auth Service --> Microservices

API Gateway: Entry point, handles authentication, routing.

Authentication Service: Issues JWT tokens and validates users.

Microservices: Business logic services behind the gateway.

Endpoints
Authentication
Method	Endpoint	Description
POST	/auth/login	Generate JWT token
POST	/auth/register	Register new users (optional)
Microservices (Example)
Method	Endpoint	Description
GET	/users/**	User management API
GET	/orders/**	Order management API

All protected endpoints require an Authorization header:
Authorization: Bearer <JWT_TOKEN>

Authentication

Users authenticate via /auth/login.

Upon successful login, a JWT token is returned.

The token must be included in the Authorization header for all subsequent requests.

Example:

GET /users/123
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI...
