# Fitness App

A **microservices-based fitness application** built with **Java, Spring Boot, and Spring Cloud**. The application allows users to register, track fitness activities, and receive AI-powered fitness recommendations based on their activity data.

The system follows a distributed microservices architecture using **Eureka Service Discovery, Spring Cloud Config Server, Spring Cloud Gateway, RabbitMQ, PostgreSQL, MongoDB, Keycloak, and Google Gemini API**.

---

## Architecture

```text
                              ┌─────────────────────┐
                              │       Client        │
                              └──────────┬──────────┘
                                         │
                                         ▼
                              ┌─────────────────────┐
                              │    API Gateway      │
                              │       :8080         │
                              │                     │
                              │ OAuth2 / JWT        │
                              │ Routing & Security  │
                              └──────────┬──────────┘
                                         │
                   ┌─────────────────────┼─────────────────────┐
                   │                     │                     │
                   ▼                     ▼                     ▼
          ┌────────────────┐    ┌────────────────┐    ┌────────────────┐
          │  User Service  │    │Activity Service│    │   AI Service   │
          │     :8081      │    │     :8082      │    │     :8083      │
          └───────┬────────┘    └───────┬────────┘    └───────┬────────┘
                  │                     │                     │
                  ▼                     ▼                     ▼
          ┌───────────────┐     ┌───────────────┐     ┌───────────────┐
          │  PostgreSQL   │     │    MongoDB    │     │    MongoDB    │
          │ fitness_user  │     │ fitness_      │     │ fitness_ai_   │
          │     _db       │     │ activity_db   │     │recommendation │
          └───────────────┘     └───────────────┘     │     _db       │
                                                      └───────────────┘
                                                              ▲
                                                              │
                              ┌────────────────────────────────┘
                              │
                      ┌───────┴────────┐
                      │    RabbitMQ    │
                      │                │
                      │ fitness.exchange
                      │ activity.queue │
                      │ activity.tracking
                      └───────┬────────┘
                              │
                              ▼
                       AI Processing
                              │
                              ▼
                       Google Gemini API


        ┌─────────────────────┐
        │   Eureka Server     │
        │       :8761         │
        │  Service Discovery  │
        └─────────────────────┘

        ┌─────────────────────┐
        │   Config Server     │
        │       :8888         │
        │ Centralized Config  │
        └─────────────────────┘

        ┌─────────────────────┐
        │      Keycloak       │
        │       :8181         │
        │   OAuth2 / JWT      │
        └─────────────────────┘
```

---

## Features

- User registration and profile management
- User existence validation
- Fitness activity tracking
- Activity history retrieval
- Activity lookup by ID
- MongoDB-based activity storage
- PostgreSQL-based user storage
- Service discovery using Eureka
- Centralized configuration using Spring Cloud Config Server
- API routing through Spring Cloud Gateway
- OAuth2 Resource Server / JWT authentication
- Keycloak integration
- Asynchronous activity processing using RabbitMQ
- AI-powered fitness activity analysis
- Google Gemini API integration
- AI-generated:
  - Overall activity analysis
  - Pace analysis
  - Heart-rate analysis
  - Calorie analysis
  - Improvement recommendations
  - Workout suggestions
  - Safety guidelines
- MongoDB persistence for AI recommendations

---

# Tech Stack

### Backend

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring%20Security-6DB33F?style=for-the-badge&logo=springsecurity&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=hibernate&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

### Microservices & Distributed Systems

![Eureka](https://img.shields.io/badge/Netflix%20Eureka-Service%20Discovery-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![Config Server](https://img.shields.io/badge/Spring%20Cloud%20Config-Centralized%20Config-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![Gateway](https://img.shields.io/badge/Spring%20Cloud%20Gateway-API%20Gateway-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![OAuth2](https://img.shields.io/badge/OAuth2-Authorization-3C3C3C?style=for-the-badge&logo=oauth&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-Authentication-000000?style=for-the-badge&logo=jsonwebtokens&logoColor=white)
![Keycloak](https://img.shields.io/badge/Keycloak-Identity%20%26%20Access-4D4D4D?style=for-the-badge&logo=keycloak&logoColor=white)

### Databases

![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)
![MongoDB](https://img.shields.io/badge/MongoDB-47A248?style=for-the-badge&logo=mongodb&logoColor=white)

### Messaging & Communication

![RabbitMQ](https://img.shields.io/badge/RabbitMQ-FF6600?style=for-the-badge&logo=rabbitmq&logoColor=white)
![WebClient](https://img.shields.io/badge/WebClient-Synchronous%20Communication-6DB33F?style=for-the-badge&logo=spring&logoColor=white)

### AI

![Google Gemini](https://img.shields.io/badge/Google%20Gemini-AI%20Recommendations-4285F4?style=for-the-badge&logo=google&logoColor=white)

### Development Tools

![Git](https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white)
![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ%20IDEA-000000?style=for-the-badge&logo=intellijidea&logoColor=white)
![Postman](https://img.shields.io/badge/Postman-FF6C37?style=for-the-badge&logo=postman&logoColor=white)

---

## Architecture at a Glance

```text
┌──────────────────────────────────────────────────────────────┐
│                        FITNESS APP                           │
├──────────────────────────────────────────────────────────────┤
│                                                              │
│  Java 17 + Spring Boot                                      │
│                                                              │
│  ┌────────────┐   ┌──────────────┐   ┌──────────────┐      │
│  │   Eureka   │   │ Config       │   │ API Gateway  │      │
│  │  Discovery │   │ Server       │   │ OAuth2 + JWT │      │
│  └────────────┘   └──────────────┘   └──────┬───────┘      │
│                                              │              │
│                 ┌────────────────────────────┼─────────┐    │
│                 │                            │         │    │
│                 ▼                            ▼         ▼    │
│          ┌─────────────┐             ┌────────────┐ ┌─────┐│
│          │User Service │             │  Activity  │ │ AI  ││
│          │ PostgreSQL  │             │  Service   │ │Svc  ││
│          └─────────────┘             │  MongoDB   │ │Gemini│
│                                      └─────┬──────┘ └──┬──┘│
│                                            │            │   │
│                                            ▼            │   │
│                                        RabbitMQ ────────┘   │
│                                                              │
└──────────────────────────────────────────────────────────────┘
```

---

# Microservices

The application consists of six Spring Boot applications.

| Service | Port | Responsibility |
|---|---:|---|
| Eureka Server | `8761` | Service discovery |
| Config Server | `8888` | Centralized configuration |
| User Service | `8081` | User management |
| Activity Service | `8082` | Fitness activity management |
| AI Service | `8083` | AI-based recommendations |
| API Gateway | `8080` | API routing and authentication |

---

# 1. Eureka Server

Directory:

```text
eureka/
```

The Eureka Server provides service discovery for the microservices.

It is configured using:

```java
@EnableEurekaServer
```

The other services register themselves with Eureka and communicate using service names such as:

```text
USER-SERVICE
ACTIVITY-SERVICE
AI-SERVICE
```

### Port

```text
8761
```

### Responsibilities

- Service registration
- Service discovery
- Maintaining registered service instances
- Enabling load-balanced communication between services

Eureka Dashboard:

```text
http://localhost:8761
```

---

# 2. Config Server

Directory:

```text
configserver/
```

The Config Server provides centralized configuration for all microservices.

It uses Spring Cloud Config Server with the `native` profile.

### Port

```text
8888
```

Configuration files:

```text
configserver/src/main/resources/config/
```

Available configurations:

```text
activity-service.yml
ai-service.yml
api-gateway.yml
eureka-service.yml
user-service.yml
```

The services import their configuration from:

```text
http://localhost:8888
```

### Responsibilities

- Centralized configuration
- Service-specific configuration
- Database configuration
- Eureka configuration
- RabbitMQ configuration
- API Gateway routing configuration
- Gemini API configuration
- OAuth2 configuration

---

# 3. User Service

Directory:

```text
userservice/
```

The User Service manages application users.

### Port

```text
8081
```

### Database

PostgreSQL

Database:

```text
fitness_user_db
```

The service uses:

- Spring Data JPA
- Hibernate
- PostgreSQL
- Bean Validation

### User Model

```text
id
email
password
firstName
lastName
role
createdAt
updatedAt
```

Supported roles:

```text
USER
ADMIN
```

---

## User Service API

### Register User

```http
POST /api/users/register
```

Example:

```json
{
  "email": "user@example.com",
  "password": "password123",
  "firstName": "John",
  "lastName": "Doe"
}
```

---

### Get User Profile

```http
GET /api/users/{userId}
```

---

### Validate User

```http
GET /api/users/{userId}/validate
```

This endpoint is used internally by the Activity Service to verify that a user exists before an activity is stored.

---

### Hello

```http
GET /api/users/hello
```

---

# 4. Activity Service

Directory:

```text
activityservice/
```

The Activity Service handles fitness activity tracking and activity history.

### Port

```text
8082
```

### Database

MongoDB

Database:

```text
fitness_activity_db
```

Collection:

```text
activities
```

### Supported Activity Types

```text
RUNNING
WALKING
CYCLING
SWIMMING
WEIGHT_TRAINING
YOGA
HIIT
CARDIO
STRETCHING
OTHER
```

---

## Activity Model

```text
id
userId
type
duration
caloriesBurned
startTime
additionalMetrics
createdAt
updatedAt
```

Additional metrics are stored as:

```text
Map<String, Object>
```

allowing different activity types to store additional information.

---

## Activity Service API

### Track Activity

```http
POST /api/activities
```

Example:

```json
{
  "userId": "USER_ID",
  "type": "RUNNING",
  "duration": 30,
  "caloriesBurned": 250,
  "startTime": "2026-10-04T07:30:00",
  "additionalMetrics": {
    "distance": 5.2,
    "averageHeartRate": 145
  }
}
```

The Activity Service:

1. Validates the user through the User Service.
2. Saves the activity in MongoDB.
3. Publishes the activity to RabbitMQ.
4. Returns the activity response.

---

### Get User Activities

```http
GET /api/activities
```

Required header:

```http
X-User-ID: USER_ID
```

---

### Get Activity by ID

```http
GET /api/activities/{activityId}
```

---

### Hello

```http
GET /api/activities/hello
```

---

# 5. AI Service

Directory:

```text
aiservice/
```

The AI Service generates personalized fitness recommendations based on recorded activities.

### Port

```text
8083
```

### Database

MongoDB

Database:

```text
fitness_ai_recommendation_db
```

Collection:

```text
recommendations
```

---

## AI Processing Flow

```text
RabbitMQ
    │
    ▼
ActivityMessageListener
    │
    ▼
ActivityAiService
    │
    ▼
GeminiService
    │
    ▼
Google Gemini API
    │
    ▼
AI-generated JSON
    │
    ▼
Recommendation
    │
    ▼
MongoDB
```

The AI analyzes:

- Activity type
- Duration
- Calories burned
- Additional activity metrics

The generated recommendation contains:

```text
Analysis
├── Overall
├── Pace
├── Heart Rate
└── Calories Burned

Improvements
├── Area
└── Recommendation

Suggestions
├── Workout
└── Description

Safety
└── Safety Guidelines
```

---

## Recommendation Model

```text
id
activityId
userId
activityType
recommendation
improvements
suggestions
safety
createdAt
```

---

## AI Service API

### Get User Recommendations

```http
GET /api/recommendations/user/{userId}
```

---

### Get Activity Recommendation

```http
GET /api/recommendations/activity/{activityId}
```

---

### Hello

```http
GET /api/recommendations/hello
```

---

# 6. API Gateway

Directory:

```text
gateway/
```

The API Gateway is the entry point for client requests.

### Port

```text
8080
```

It uses:

- Spring Cloud Gateway
- WebFlux
- Eureka Client
- Spring Cloud Config
- OAuth2 Resource Server
- JWT authentication

---

## Gateway Routes

### User Service

```text
/api/users/**
        ↓
lb://USER-SERVICE
```

### Activity Service

```text
/api/activities/**
        ↓
lb://ACTIVITY-SERVICE
```

### AI Service

```text
/api/recommendations/**
        ↓
lb://AI-SERVICE
```

The `lb://` scheme enables service discovery and load balancing through Eureka.

---

# Authentication & Security

The API Gateway is configured as an OAuth2 Resource Server.

JWT authentication is handled using Spring Security.

The gateway obtains the JWT public keys from Keycloak:

```text
http://localhost:8181/realms/fitness-oauth2/protocol/openid-connect/certs
```

The configured Keycloak realm is:

```text
fitness-oauth2
```

Keycloak:

```text
http://localhost:8181
```

The gateway requires authentication for API exchanges.

---

# RabbitMQ

RabbitMQ is used for asynchronous communication between the Activity Service and AI Service.

### Exchange

```text
fitness.exchange
```

### Queue

```text
activity.queue
```

### Routing Key

```text
activity.tracking
```

---

## RabbitMQ Flow

```text
Activity Service
      │
      │ Publish Activity
      ▼
RabbitMQ
      │
      ▼
activity.queue
      │
      ▼
AI Service
      │
      ▼
Gemini API
      │
      ▼
Recommendation
```

This decouples activity creation from AI processing.

The client does not need to wait for Gemini to generate the recommendation before the activity is saved.

---

# Database Architecture

The project follows a **database-per-service** approach.

```text
                    Fitness Application
                           │
             ┌─────────────┴─────────────┐
             │                           │
             ▼                           ▼
       PostgreSQL                    MongoDB
             │                           │
             ▼                           ├── fitness_activity_db
    fitness_user_db                     │
                                        └── fitness_ai_recommendation_db
```

| Service | Database | Technology |
|---|---|---|
| User Service | `fitness_user_db` | PostgreSQL |
| Activity Service | `fitness_activity_db` | MongoDB |
| AI Service | `fitness_ai_recommendation_db` | MongoDB |

---

# Inter-Service Communication

The project uses both synchronous and asynchronous communication.

## Synchronous Communication

The Activity Service validates users through the User Service using `WebClient`.

```text
Activity Service
      │
      │ WebClient
      ▼
User Service
      │
      ▼
PostgreSQL
```

Service discovery is handled through Eureka.

---

## Asynchronous Communication

Activity processing uses RabbitMQ.

```text
Activity Service
      │
      ▼
RabbitMQ
      │
      ▼
AI Service
```

This improves decoupling between the Activity and AI services.

---

# Complete Activity-to-AI Flow

```text
                    POST /api/activities
                            │
                            ▼
                    ┌───────────────┐
                    │ API Gateway   │
                    │     :8080     │
                    └───────┬───────┘
                            │
                            ▼
                    ┌───────────────┐
                    │Activity Service│
                    │     :8082     │
                    └───────┬───────┘
                            │
                     Validate User
                            │
                            ▼
                    ┌───────────────┐
                    │ User Service  │
                    │     :8081     │
                    └───────────────┘

                            │
                       User Valid
                            │
                            ▼
                    ┌───────────────┐
                    │    MongoDB    │
                    │Activity Store │
                    └───────────────┘
                            │
                            │ Publish
                            ▼
                    ┌───────────────┐
                    │   RabbitMQ    │
                    │activity.queue │
                    └───────┬───────┘
                            │
                            ▼
                    ┌───────────────┐
                    │   AI Service  │
                    │     :8083     │
                    └───────┬───────┘
                            │
                            ▼
                    ┌───────────────┐
                    │ Gemini API    │
                    └───────┬───────┘
                            │
                            ▼
                    ┌───────────────┐
                    │Recommendation │
                    │    MongoDB    │
                    └───────────────┘
```

---

# Project Structure

```text
fitness-app/
│
├── eureka/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── org/example/eureka/
│   │   │   │       └── EurekaApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   ├── pom.xml
│   └── mvnw
│
├── configserver/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── org/example/configserver/
│   │   │   │       └── ConfigserverApplication.java
│   │   │   └── resources/
│   │   │       ├── application.yml
│   │   │       └── config/
│   │   │           ├── activity-service.yml
│   │   │           ├── ai-service.yml
│   │   │           ├── api-gateway.yml
│   │   │           ├── eureka-service.yml
│   │   │           └── user-service.yml
│   │   └── test/
│   ├── pom.xml
│   └── mvnw
│
├── userservice/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── org/example/userservice/
│   │   │   │       ├── controller/
│   │   │   │       │   ├── HelloController.java
│   │   │   │       │   └── UserController.java
│   │   │   │       ├── dto/
│   │   │   │       │   ├── UserRequest.java
│   │   │   │       │   └── UserResponse.java
│   │   │   │       ├── model/
│   │   │   │       │   ├── User.java
│   │   │   │       │   └── UserRole.java
│   │   │   │       ├── repository/
│   │   │   │       │   └── UserRepository.java
│   │   │   │       ├── service/
│   │   │   │       │   └── UserService.java
│   │   │   │       └── UserserviceApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   ├── pom.xml
│   └── mvnw
│
├── activityservice/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── org/example/activityservice/
│   │   │   │       ├── config/
│   │   │   │       │   ├── MongoConfig.java
│   │   │   │       │   ├── RabbitMqConfig.java
│   │   │   │       │   └── WebClientConfig.java
│   │   │   │       ├── controller/
│   │   │   │       │   ├── ActivityController.java
│   │   │   │       │   └── HelloController.java
│   │   │   │       ├── dto/
│   │   │   │       │   ├── ActivityRequest.java
│   │   │   │       │   └── ActivityResponse.java
│   │   │   │       ├── model/
│   │   │   │       │   ├── Activity.java
│   │   │   │       │   └── ActivityType.java
│   │   │   │       ├── repository/
│   │   │   │       │   └── ActivityRepository.java
│   │   │   │       ├── service/
│   │   │   │       │   ├── ActivityService.java
│   │   │   │       │   └── UserValidationService.java
│   │   │   │       └── ActivityserviceApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   ├── pom.xml
│   └── mvnw
│
├── aiservice/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── org/example/aiservice/
│   │   │   │       ├── config/
│   │   │   │       │   ├── MongoConfig.java
│   │   │   │       │   ├── RabbitMqConfig.java
│   │   │   │       │   └── WebClientConfig.java
│   │   │   │       ├── controller/
│   │   │   │       │   ├── HelloController.java
│   │   │   │       │   └── RecommendationController.java
│   │   │   │       ├── model/
│   │   │   │       │   ├── Activity.java
│   │   │   │       │   ├── ActivityType.java
│   │   │   │       │   └── Recommendation.java
│   │   │   │       ├── repository/
│   │   │   │       │   └── RecommendationRepository.java
│   │   │   │       ├── service/
│   │   │   │       │   ├── ActivityAiService.java
│   │   │   │       │   ├── ActivityMessageListener.java
│   │   │   │       │   ├── GeminiService.java
│   │   │   │       │   └── RecommendationService.java
│   │   │   │       └── AiserviceApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   ├── pom.xml
│   └── mvnw
│
└── gateway/
    ├── src/
    │   ├── main/
    │   │   ├── java/
    │   │   │   └── org/example/gateway/
    │   │   │       ├── config/
    │   │   │       │   └── SecurityConfig.java
    │   │   │       └── GatewayApplication.java
    │   │   └── resources/
    │   │       └── application.yml
    │   └── test/
    ├── pom.xml
    └── mvnw
```

---

# API Reference

All client-facing APIs can be accessed through:

```text
http://localhost:8080
```

## User APIs

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/users/register` | Register a new user |
| `GET` | `/api/users/{userId}` | Get user profile |
| `GET` | `/api/users/{userId}/validate` | Validate user |
| `GET` | `/api/users/hello` | User service test endpoint |

## Activity APIs

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/activities` | Create fitness activity |
| `GET` | `/api/activities` | Get user activities |
| `GET` | `/api/activities/{activityId}` | Get activity by ID |
| `GET` | `/api/activities/hello` | Activity service test endpoint |

## Recommendation APIs

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/recommendations/user/{userId}` | Get user recommendations |
| `GET` | `/api/recommendations/activity/{activityId}` | Get recommendation for activity |
| `GET` | `/api/recommendations/hello` | AI service test endpoint |

---

# Prerequisites

Install the following before running the project:

- Java 17+
- Maven
- PostgreSQL
- MongoDB or MongoDB Atlas
- RabbitMQ
- Keycloak
- Git

You also need a Google Gemini API key for AI recommendations.

---

# Configuration

The project uses Spring Cloud Config Server for centralized configuration.

Configuration files are located at:

```text
configserver/src/main/resources/config/
```

The AI Service requires:

```text
GEMINI_API_URL
GEMINI_API_KEY
```

Example:

```env
GEMINI_API_URL=<your-gemini-api-url>
GEMINI_API_KEY=<your-gemini-api-key>
```

For production, database credentials, RabbitMQ credentials, MongoDB connection strings, OAuth2 configuration, and API keys should be provided through environment variables or a secure secrets manager.

---

# Required Infrastructure

## PostgreSQL

User Service expects PostgreSQL on:

```text
localhost:5432
```

Database:

```text
fitness_user_db
```

---

## MongoDB

Activity Service:

```text
fitness_activity_db
```

AI Service:

```text
fitness_ai_recommendation_db
```

MongoDB Atlas can also be used.

---

## RabbitMQ

Default configuration:

```text
Host: localhost
Port: 5672
Username: guest
Password: guest
```

---

## Keycloak

Keycloak is expected at:

```text
http://localhost:8181
```

Realm:

```text
fitness-oauth2
```

---

# Running the Application

Start the infrastructure and services in the following order.

### 1. PostgreSQL

Make sure PostgreSQL is running and the required database exists.

### 2. MongoDB

Start MongoDB or configure your MongoDB Atlas connection.

### 3. RabbitMQ

Start RabbitMQ on port `5672`.

### 4. Keycloak

Start Keycloak on port `8181` and configure the required realm.

### 5. Config Server

```bash
cd configserver
./mvnw spring-boot:run
```

Windows:

```bash
mvnw.cmd spring-boot:run
```

Runs on:

```text
http://localhost:8888
```

### 6. Eureka Server

```bash
cd eureka
./mvnw spring-boot:run
```

Windows:

```bash
mvnw.cmd spring-boot:run
```

Runs on:

```text
http://localhost:8761
```

### 7. User Service

```bash
cd userservice
./mvnw spring-boot:run
```

Windows:

```bash
mvnw.cmd spring-boot:run
```

Runs on:

```text
http://localhost:8081
```

### 8. Activity Service

```bash
cd activityservice
./mvnw spring-boot:run
```

Windows:

```bash
mvnw.cmd spring-boot:run
```

Runs on:

```text
http://localhost:8082
```

### 9. AI Service

```bash
cd aiservice
./mvnw spring-boot:run
```

Windows:

```bash
mvnw.cmd spring-boot:run
```

Runs on:

```text
http://localhost:8083
```

### 10. API Gateway

```bash
cd gateway
./mvnw spring-boot:run
```

Windows:

```bash
mvnw.cmd spring-boot:run
```

Runs on:

```text
http://localhost:8080
```

---

# Startup Order

```text
PostgreSQL
     │
MongoDB
     │
RabbitMQ
     │
Keycloak
     │
     ▼
Config Server
     │
     ▼
Eureka Server
     │
     ├──────────► User Service
     │
     ├──────────► Activity Service
     │
     ├──────────► AI Service
     │
     ▼
API Gateway
```

---

# Example End-to-End Usage

## 1. Register a User

```http
POST http://localhost:8080/api/users/register
Content-Type: application/json
```

```json
{
  "email": "john@example.com",
  "password": "password123",
  "firstName": "John",
  "lastName": "Doe"
}
```

---

## 2. Track an Activity

```http
POST http://localhost:8080/api/activities
Content-Type: application/json
```

```json
{
  "userId": "USER_ID",
  "type": "RUNNING",
  "duration": 30,
  "caloriesBurned": 250,
  "startTime": "2026-10-04T07:30:00",
  "additionalMetrics": {
    "distance": 5.2,
    "averageHeartRate": 145
  }
}
```

The Activity Service:

```text
1. Validates the user.
2. Stores the activity.
3. Publishes an event to RabbitMQ.
```

---

## 3. AI Processing

The AI Service consumes the activity message and sends the activity information to Google Gemini.

Gemini generates a structured fitness recommendation.

The recommendation is stored in:

```text
fitness_ai_recommendation_db
```

---

## 4. Retrieve Recommendation

```http
GET http://localhost:8080/api/recommendations/activity/{activityId}
```

---

# Project Structure

```text
fitness-app/
│
├── activityservice/     # Fitness activity management
├── aiservice/           # AI recommendation service
├── configserver/        # Centralized configuration
├── eureka/              # Service discovery
├── gateway/             # API Gateway and security
├── userservice/         # User management
├── .env                 # Local environment variables
└── README.md
```

---

# Design & Architecture Concepts

This project demonstrates several real-world backend and distributed-system concepts.

### Microservices Architecture

Application functionality is divided into independent services:

```text
User Service
Activity Service
AI Service
```

### Service Discovery

Netflix Eureka provides service registration and discovery.

### API Gateway

Spring Cloud Gateway acts as the single entry point for external requests.

### Centralized Configuration

Spring Cloud Config Server manages service configuration.

### Database per Service

Each service owns its own database.

```text
User Service       → PostgreSQL
Activity Service   → MongoDB
AI Service         → MongoDB
```

### Synchronous Communication

WebClient is used for user validation between services.

### Asynchronous Communication

RabbitMQ is used to process activities asynchronously.

### Event-Driven Architecture

Creating an activity publishes an event that is consumed by the AI Service.

### AI Integration

Google Gemini analyzes fitness activities and generates recommendations.

### OAuth2 / JWT Security

The API Gateway validates JWT tokens using Keycloak and Spring Security.

---

# Error Handling & Resilience

The AI Service contains fallback handling when the Gemini response cannot be parsed successfully.

The Activity Service also handles RabbitMQ publishing failures so that an already-persisted activity is not lost simply because asynchronous processing failed.

For a production system, this can be further improved with:

- Retry mechanisms
- Dead-letter queues
- Circuit breakers
- Distributed tracing
- Centralized logging
- Health monitoring

---

# Testing

Each service contains Spring Boot tests under:

```text
src/test/java/
```

Run tests from an individual service:

```bash
./mvnw test
```

Windows:

```bash
mvnw.cmd test
```

---

# Building the Services

From any service directory:

```bash
./mvnw clean package
```

Windows:

```bash
mvnw.cmd clean package
```

The generated JAR file will be available under:

```text
target/
```

---

# Environment Variables

The AI Service uses environment variables for Gemini configuration:

```env
GEMINI_API_URL=<your-gemini-api-url>
GEMINI_API_KEY=<your-gemini-api-key>
```

Recommended environment variables for deployment include:

```text
DATABASE_URL
DATABASE_USERNAME
DATABASE_PASSWORD
MONGODB_URI
RABBITMQ_HOST
RABBITMQ_PORT
RABBITMQ_USERNAME
RABBITMQ_PASSWORD
GEMINI_API_URL
GEMINI_API_KEY
KEYCLOAK_URL
```

Never commit real credentials, API keys, database passwords, or JWT secrets to GitHub.

---

# Security Note

Before making the repository public, review all configuration files for credentials.

In particular, check:

```text
configserver/src/main/resources/config/
```

Any hardcoded database passwords, MongoDB credentials, API keys, or other secrets should be:

1. Rotated/revoked.
2. Removed from the source code.
3. Replaced with environment variables.
4. Added to `.gitignore` where appropriate.

For example:

```yaml
spring:
  datasource:
    url: ${DB_URL}
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}
```

MongoDB:

```yaml
spring:
  mongodb:
    uri: ${MONGODB_URI}
```

Gemini:

```yaml
gemini:
  api:
    url: ${GEMINI_API_URL}
    key: ${GEMINI_API_KEY}
```

---

# Future Improvements

- Password hashing using BCrypt
- Complete Keycloak authentication flow
- Role-based authorization
- Global exception handling
- Swagger / OpenAPI documentation
- Dockerization of all services
- Docker Compose for complete local development
- Spring Boot Actuator
- Distributed tracing
- Centralized logging
- Resilience4j circuit breakers
- RabbitMQ retry and dead-letter queue handling
- Improved AI response validation
- Advanced fitness analytics
- Frontend application
- CI/CD pipeline
- Production-ready secrets management
- Kubernetes deployment

---

# Key Ports

| Component | Port |
|---|---:|
| API Gateway | `8080` |
| User Service | `8081` |
| Activity Service | `8082` |
| AI Service | `8083` |
| Config Server | `8888` |
| Eureka Server | `8761` |
| Keycloak | `8181` |
| PostgreSQL | `5432` |
| RabbitMQ | `5672` |

---

# Core Technologies

| Category | Technologies |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot |
| Microservices | Spring Cloud |
| Service Discovery | Netflix Eureka |
| Configuration | Spring Cloud Config |
| API Gateway | Spring Cloud Gateway |
| Security | Spring Security, OAuth2, JWT |
| Identity Provider | Keycloak |
| User Database | PostgreSQL |
| Activity Database | MongoDB |
| Recommendation Database | MongoDB |
| Messaging | RabbitMQ, Spring AMQP |
| Communication | WebClient |
| AI | Google Gemini API |
| Build Tool | Maven |
| Version Control | Git, GitHub |
| API Testing | Postman |

---

# Summary

Fitness App is a distributed, event-driven fitness platform demonstrating how modern Spring Boot microservices can work together to provide fitness tracking and AI-powered recommendations.

The complete workflow is:

```text
                    ┌───────────────┐
                    │     User      │
                    └───────┬───────┘
                            │
                            ▼
                    ┌───────────────┐
                    │ API Gateway   │
                    │ OAuth2 + JWT  │
                    └───────┬───────┘
                            │
                ┌───────────┼───────────┐
                │           │           │
                ▼           ▼           ▼
             User       Activity        AI
            Service      Service      Service
                │           │           │
                ▼           ▼           │
           PostgreSQL    MongoDB         │
                            │            │
                            ▼            │
                         RabbitMQ        │
                            │            │
                            └────────────┘
                                 │
                                 ▼
                           Gemini API
                                 │
                                 ▼
                         AI Recommendation
                                 │
                                 ▼
                              MongoDB
```

The project brings together:

**Java 17 + Spring Boot + Spring Cloud + Eureka + Config Server + API Gateway + Spring Security + OAuth2/JWT + Keycloak + PostgreSQL + MongoDB + RabbitMQ + Google Gemini API**

to build a scalable, distributed, event-driven fitness backend with AI-powered recommendations.
