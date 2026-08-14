# 🚀 SprintForge — Agile Delivery Platform

**SprintForge** is a production-oriented **Spring Boot microservices-based Agile Delivery Platform** for managing projects, tasks, users, notifications, and audit activities.

The system is designed using independently deployable microservices and follows a distributed architecture with **API Gateway, Eureka Service Discovery, JWT Authentication, RBAC, OpenFeign, Resilience4J, Redis, Docker, Docker Compose, Jenkins CI/CD, and AWS deployment**.

---

## 🏗️ Architecture

```text
                         ┌──────────────────────┐
                         │       Client         │
                         │  Web / Postman / UI  │
                         └──────────┬───────────┘
                                    │
                                    ▼
                         ┌──────────────────────┐
                         │    API Gateway       │
                         │       :8080          │
                         │ Routing + JWT        │
                         └──────────┬───────────┘
                                    │
          ┌─────────────────────────┼─────────────────────────┐
          │                         │                         │
          ▼                         ▼                         ▼
   ┌─────────────┐           ┌─────────────┐           ┌─────────────┐
   │ Auth Service│           │ User Service│           │Project      │
   │    :8081    │           │    :8082    │           │Service :8083│
   └─────────────┘           └─────────────┘           └─────────────┘
          │                         │                         │
          └─────────────────────────┼─────────────────────────┘
                                    │
          ┌─────────────────────────┼─────────────────────────┐
          │                         │                         │
          ▼                         ▼                         ▼
   ┌─────────────┐           ┌─────────────┐           ┌─────────────┐
   │Task Service │           │Notification │           │Audit Service│
   │    :8084    │           │Service :8085│           │    :8086    │
   └─────────────┘           └─────────────┘           └─────────────┘


                  ┌────────────────────────────┐
                  │     Eureka Server :8761    │
                  │    Service Discovery       │
                  └────────────────────────────┘

                  ┌────────────────────────────┐
                  │      Redis Stack :6379    │
                  │          Caching           │
                  └────────────────────────────┘

                  ┌────────────────────────────┐
                  │       AWS Infrastructure   │
                  │       EC2 + RDS            │
                  └────────────────────────────┘
```

---

# ✨ Key Features

* 🔐 JWT-based Authentication
* 👥 Role-Based Access Control (RBAC)
* 🌐 Centralized API Gateway
* 🔎 Eureka Service Discovery
* 🔗 OpenFeign inter-service communication
* 🛡️ Resilience4J fault tolerance
* ⚡ Redis caching
* 📁 Project management
* ✅ Task management
* 🔔 Notification handling
* 📝 Audit tracking
* 🐳 Docker containerization
* 🐳 Docker Compose orchestration
* 📊 JMeter performance testing
* 🔄 Jenkins CI/CD
* ☁️ AWS deployment
* 🗄️ PostgreSQL database
* 📦 Independently deployable services

---

# 🧩 Microservices

| Service              | Port | Responsibility                          |
| -------------------- | ---: | --------------------------------------- |
| API Gateway          | 8080 | Central entry point and request routing |
| Auth Service         | 8081 | Registration, login and JWT generation  |
| User Service         | 8082 | User and profile management             |
| Project Service      | 8083 | Project management                      |
| Task Service         | 8084 | Task management                         |
| Notification Service | 8085 | Notification processing                 |
| Audit Service        | 8086 | Audit and activity tracking             |
| Eureka Server        | 8761 | Service registration and discovery      |
| Redis Stack          | 6379 | Application caching                     |

---

# 🛠️ Technology Stack

## Backend

* Java
* Spring Boot
* Spring Security
* Spring Data JPA
* Hibernate
* REST APIs

## Microservices

* Spring Cloud Gateway
* Netflix Eureka
* OpenFeign
* Resilience4J

## Security

* JWT Authentication
* Role-Based Access Control (RBAC)

## Database & Caching

* PostgreSQL
* Redis Stack

## DevOps & Deployment

* Docker
* Docker Compose
* Jenkins
* GitHub
* AWS EC2
* AWS RDS

## Testing

* JUnit
* Postman
* Apache JMeter

---

# 🔐 Authentication & Authorization

SprintForge uses **JWT-based stateless authentication**.

```text
Client
   │
   │ Login
   ▼
Auth Service
   │
   │ JWT Token
   ▼
Client
   │
   │ Authorization: Bearer <JWT>
   ▼
API Gateway
   │
   │ JWT Validation
   ▼
Downstream Service
```

The API Gateway validates incoming JWT tokens before forwarding protected requests to downstream services.

Role-based authorization is implemented using **RBAC**.

---

# 🌐 API Gateway

The **Spring Cloud Gateway** acts as the single entry point for client requests.

```text
Client
   │
   ▼
API Gateway :8080
   │
   ├── /api/auth/**      → Auth Service
   ├── /api/users/**     → User Service
   ├── /api/projects/**  → Project Service
   ├── /api/tasks/**     → Task Service
   ├── /api/notifications/** → Notification Service
   └── /api/audit/**     → Audit Service
```

Benefits:

* Centralized routing
* Centralized security
* Single entry point
* Reduced exposure of internal services
* Easier request management

---

# 🔎 Eureka Service Discovery

SprintForge uses **Netflix Eureka** for dynamic service registration and discovery.

Each microservice registers itself with Eureka.

```text
                 Eureka Server
                     :8761
                       │
        ┌──────────────┼──────────────┐
        ▼              ▼              ▼
   Auth Service   User Service   Project Service
        │              │              │
        └──────────────┼──────────────┘
                       │
                 Other Services
```

Services communicate using logical service names rather than hardcoded service IP addresses.

---

# 🔗 Inter-Service Communication

**OpenFeign** is used for communication between microservices.

Example:

```java
@FeignClient(name = "USER-SERVICE")
public interface UserClient {

    @GetMapping("/users/{id}")
    UserResponse getUser(@PathVariable Long id);
}
```

Eureka resolves the service name and provides the available service instance.

---

# 🛡️ Fault Tolerance with Resilience4J

SprintForge uses **Resilience4J** to prevent failures in one service from cascading through the system.

```text
Service A
    │
    │ OpenFeign
    ▼
Service B
    │
    ├── Success
    │
    └── Failure
          │
          ▼
      Resilience4J
          │
          ▼
       Fallback
```

This improves application reliability when downstream services become unavailable.

---

# ⚡ Redis Caching

Redis Stack is integrated for caching frequently accessed data.

```text
Client
  │
  ▼
Service
  │
  ▼
Redis Cache
  │
  ├── Cache Hit  → Return cached data
  │
  └── Cache Miss → Database → Store in Redis
```

### Benefits

* Faster response times
* Reduced database queries
* Lower database load
* Improved application performance

---

# 🐳 Docker

Each Spring Boot microservice is packaged as an executable JAR and containerized using Docker.

Example:

```bash
docker build -t sprintforge-user-service .
```

Run:

```bash
docker run -d \
  --name user-service \
  -p 8082:8082 \
  sprintforge-user-service
```

Every service has its own Docker image and container.

---

# 🐳 Docker Compose

The complete SprintForge platform can be started with a single command:

```bash
docker compose up -d
```

Check services:

```bash
docker compose ps
```

Stop the platform:

```bash
docker compose down
```

Docker Compose manages:

* Microservice containers
* Redis
* Docker network
* Port mappings
* Service configuration

---

# 🌐 Docker Network

All application containers communicate through a dedicated Docker network.

```text
                 sprintforge-network
                         │
       ┌─────────────────┼─────────────────┐
       │                 │                 │
       ▼                 ▼                 ▼
  Eureka Server      API Gateway       Redis Stack
       │                 │
       └─────────────────┼─────────────────┐
                         │                 │
                         ▼                 ▼
                    User Service      Project Service
                         │                 │
                         └───────┬─────────┘
                                 ▼
                         Other Services
```

Inside Docker, services communicate using container/service names instead of `localhost`.

---

# 📊 JMeter Performance Testing

Apache JMeter was used to validate the application's behavior under concurrent load.

### Load Test Scenario

| Metric         |      Result |
| -------------- | ----------: |
| Virtual Users  |       1,000 |
| Total Requests |      10,000 |
| Ramp-up Period | 120 seconds |
| Error Rate     |          0% |

The test validated the system under concurrent API traffic and helped evaluate application stability and performance under load.

> Performance results are specific to the tested environment, configuration, and workload.

---

# 🔄 Jenkins CI/CD

Jenkins is used to automate the build and deployment workflow.

```text
Developer
    │
    ▼
  GitHub
    │
    ▼
  Jenkins
    │
    ├── Checkout
    │
    ├── Maven Build
    │
    ├── Run Tests
    │
    ├── Build Docker Images
    │
    └── Deploy
          │
          ▼
       AWS EC2
```

This reduces manual deployment effort and provides a repeatable deployment process.

---

# ☁️ AWS Deployment

SprintForge is deployed on **AWS infrastructure** using containerized services.

### Deployment Architecture

```text
                    Internet
                       │
                       ▼
                 AWS EC2
                       │
                       ▼
              Docker Containers
                       │
       ┌───────────────┼────────────────┐
       │               │                │
       ▼               ▼                ▼
 API Gateway      Microservices       Redis
       │
       ▼
   AWS RDS
 PostgreSQL
```

### AWS Services Used

* **AWS EC2** — Application hosting
* **AWS RDS** — Managed PostgreSQL database
* **Docker** — Application containerization
* **Jenkins** — CI/CD automation
* **GitHub** — Source code repository

---

# 📈 Scalability & Reliability

The microservices architecture allows individual services to be independently deployed and scaled.

The system incorporates:

* Service discovery
* Centralized routing
* Stateless JWT authentication
* Inter-service communication
* Fault tolerance
* Redis caching
* Containerization
* Cloud deployment
* Performance testing

This architecture allows the platform to evolve without tightly coupling all business functionality into a single application.

---

# 📁 Project Structure

```text
SprintForge/
│
├── api-gateway/
│   ├── src/
│   ├── pom.xml
│   └── Dockerfile
│
├── auth-service/
│   ├── src/
│   ├── pom.xml
│   └── Dockerfile
│
├── user-service/
│   ├── src/
│   ├── pom.xml
│   └── Dockerfile
│
├── project-service/
│   ├── src/
│   ├── pom.xml
│   └── Dockerfile
│
├── task-service/
│   ├── src/
│   ├── pom.xml
│   └── Dockerfile
│
├── notification-service/
│   ├── src/
│   ├── pom.xml
│   └── Dockerfile
│
├── audit-service/
│   ├── src/
│   ├── pom.xml
│   └── Dockerfile
│
├── discovery-server/
│   ├── src/
│   ├── pom.xml
│   └── Dockerfile
│
├── config-server/
│
├── docker-compose.yml
├── .gitignore
└── README.md
```

---

# 🚀 Running Locally

## Prerequisites

Install:

* Java 17+
* Maven
* Docker Desktop
* Docker Compose
* PostgreSQL
* Git

---

## Clone Repository

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
cd SprintForge
```

---

## Start the Application

```bash
docker compose up -d
```

Verify:

```bash
docker compose ps
```

---

## Eureka Dashboard

```text
http://localhost:8761
```

---

## API Gateway

```text
http://localhost:8080
```

All client API requests should be sent through the API Gateway.

---

# 🧪 Testing

The application can be tested using:

* Postman
* JUnit
* Apache JMeter

Typical request flow:

```text
Client
   ↓
API Gateway
   ↓
JWT Validation
   ↓
Microservice
   ↓
Database / Redis
   ↓
Response
```

---

# 📌 Example API Flow

### Authentication

```text
POST /api/auth/register
POST /api/auth/login
```

### Projects

```text
POST   /api/projects
GET    /api/projects
GET    /api/projects/{id}
PUT    /api/projects/{id}
DELETE /api/projects/{id}
```

### Tasks

```text
POST   /api/tasks
GET    /api/tasks
GET    /api/tasks/{id}
PUT    /api/tasks/{id}
DELETE /api/tasks/{id}
```

> API paths may vary depending on the current service controller configuration.

---

# 🔮 Future Enhancements

Planned improvements include:

* Apache Kafka for event-driven communication
* Kubernetes orchestration
* AWS EKS
* Centralized logging
* Distributed tracing
* Prometheus monitoring
* Grafana dashboards
* Swagger/OpenAPI documentation
* Automated integration testing
* Horizontal service scaling

---

# 👨‍💻 Author

## Luv Kumar

**Java Backend Developer**

### Core Technologies

`Java` · `Spring Boot` · `Microservices` · `Spring Security` · `REST APIs` · `JPA/Hibernate` · `PostgreSQL` · `Redis` · `Docker` · `Jenkins` · `AWS`

---

# ⭐ Project Highlights

SprintForge demonstrates a production-oriented backend architecture by combining:

**Microservices + API Gateway + Service Discovery + JWT Security + RBAC + OpenFeign + Resilience4J + Redis + Docker + Docker Compose + JMeter + Jenkins + AWS**

The project focuses on building a distributed backend system that can be **developed, tested, containerized, automated, and deployed independently**.

---

## ⭐ If you find this project useful, consider giving the repository a star!
