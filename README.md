# Production Incident Simulator

A backend-focused production engineering project that simulates real-world production incidents, resilience mechanisms, observability, and monitoring.

The simulator allows developers to inject failures, monitor system behavior, persist incidents, and visualize application health through an operations dashboard.

---

## Dashboard Preview

![Operations Dashboard](screenshots/Dashboard.png)

---

## API Testing

![Postman Collection](screenshots/Postman.png)

---

## Project Overview

Production Incident Simulator was built to understand how modern backend systems behave during failures.

Instead of creating another CRUD application, this project focuses on concepts commonly used in production environments, including:

- Fault Injection
- Observability
- Metrics Collection
- Retry Mechanism
- Circuit Breaker Pattern
- Incident Timeline
- MongoDB Persistence
- Operations Dashboard

The project demonstrates how production systems detect failures, recover gracefully, and expose operational metrics.

---

## Features

### Incident Management

- Create incidents
- Retrieve incidents
- Persistent storage using MongoDB

### Fault Injection

- Simulate network latency
- Simulate service failures
- Automatic recovery after configured duration

### Observability

- Total Requests
- Slow Requests
- Average Response Time
- Maximum Response Time
- System Health Status

### Resilience

- Retry mechanism
- Circuit Breaker implementation
- Failure recovery

### Monitoring Dashboard

- Live Health Status
- Metrics Dashboard
- Active Fault Information
- Incident Timeline

---

## Tech Stack

### Backend

- Java 17
- Spring Boot
- Maven

### Database

- MongoDB

### Frontend

- HTML
- CSS
- JavaScript

### Tools

- IntelliJ IDEA
- Postman
- Git
- GitHub

---

## Project Architecture

```
                Browser Dashboard
                       │
                HTML / CSS / JS
                       │
                REST API Requests
                       │
               Spring Boot Backend
                       │
     ┌─────────────────┼──────────────────┐
     │                 │                  │
Incident Service   Fault Engine     Metrics Engine
     │                 │                  │
     └──────────────MongoDB───────────────┘
```

---

## REST APIs

### Incident APIs

| Method | Endpoint |
|---------|----------|
| POST | /incidents |
| GET | /incidents |

### Fault Injection

| Method | Endpoint |
|---------|----------|
| GET | /faults/latency/{latencyMs}/{durationMs} |
| GET | /faults/latency/off |
| POST | /faults/failure/{enabled} |
| GET | /faults/status |

### Monitoring

| Method | Endpoint |
|---------|----------|
| GET | /metrics |
| GET | /timeline |

---

# Development Journey

This project was developed incrementally to simulate how production systems evolve over time.

---

## Phase 1 – Incident Management

Repository:
**Production-Incident-Simulator-Phase-1**

Implemented:

- Spring Boot project setup
- REST APIs
- Incident CRUD
- In-memory storage using HashMap

Key Learning:

- Spring Boot fundamentals
- REST API design
- Service layer architecture

---

## Phase 2 – Fault Injection

Repository:
**Production-Incident-Simulator-Phase-2**

Implemented:

- Latency Injection
- Configurable delay simulation
- Service Failure simulation

Key Learning:

- Chaos Engineering basics
- Failure simulation
- Backend testing techniques

---

## Phase 3 – Observability

Repository:
**Production-Incident-Simulator-Phase-3**

Implemented:

- Metrics Registry
- Health Monitoring
- Response Time Tracking
- Incident Timeline

Key Learning:

- Observability
- Monitoring concepts
- Metrics collection

---

## Phase 4 – Resilience Engineering

Repository:
**Production-Incident-Simulator-Phase-4**

Implemented:

- Retry Logic
- Circuit Breaker
- Automatic Recovery

Key Learning:

- Fault tolerance
- Resilience patterns
- Distributed system reliability

---

## Phase 5 – Persistence

Repository:
**Production-Incident-Simulator-Phase-5**

Implemented:

- MongoDB Integration
- Spring Data MongoDB
- Persistent Incident Storage

Key Learning:

- NoSQL databases
- Repository Pattern
- Data persistence

---

## Phase 6 – Operations Dashboard

Repository:
**Production-Incident-Simulator-Phase-6**

Implemented:

- HTML Dashboard
- CSS UI
- JavaScript API Integration
- Live Metrics
- Timeline Visualization

Key Learning:

- Frontend integration
- REST API consumption
- Monitoring dashboards

---

## Engineering Concepts Demonstrated

- RESTful API Design
- Spring Boot Architecture
- Layered Architecture
- Dependency Injection
- Fault Injection
- Retry Pattern
- Circuit Breaker Pattern
- Observability
- Metrics Collection
- MongoDB Persistence
- Dashboard Development

---

## Future Improvements

- Docker support
- Prometheus integration
- Grafana dashboards
- JWT Authentication
- Role-Based Access Control
- Kubernetes deployment
- Distributed tracing
- Unit & Integration testing
- CI/CD with GitHub Actions

---

## How to Run

### Clone Repository

```bash
git clone https://github.com/AASIL005/PRODUCTION-INCIDENT-SIMULATOR.git
```

### Navigate

```bash
cd PRODUCTION-INCIDENT-SIMULATOR
```

### Start MongoDB

Ensure MongoDB is running locally.

### Run Application

```bash
mvn spring-boot:run
```

Application starts on:

```
http://localhost:8080
```

Dashboard:

```
http://localhost:8080
```

---

## Author

**Aasil Ali**

Aspiring Backend Software Engineer focused on backend architecture, production systems, distributed systems, and scalable software engineering.

---

## License

This project is intended for educational and portfolio purposes.
