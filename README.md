# Payment Gateway Service

Payment Gateway Service built using Spring Boot with JWT Authentication, PostgreSQL, Kafka, OpenFeign, and Docker.

This project simulates payment processing between client channels, Core Banking System, and Biller Aggregator.

---

# Features

- Create payment transaction
- Get payment transaction status
- JWT Authentication & Authorization
- Core Banking integration simulation
- Biller Aggregator integration simulation
- Kafka event publishing
- Swagger/OpenAPI documentation
- Docker support
- PostgreSQL persistence using JPA/Hibernate
- Layered Architecture (Controller → Service → Repository)

---

# Tech Stack

- Java 17
- Spring Boot 3
- Spring Security + JWT
- PostgreSQL
- Spring Data JPA
- OpenFeign
- Apache Kafka
- Docker & Docker Compose
- Swagger OpenAPI
- Maven

---

# Architecture

```text
Client Channel
(Mobile Banking / ATM / Internet Banking)
        |
        v
Payment Gateway Service
        |
        +--> Core Banking API
        |
        +--> Biller Aggregator API
        |
        +--> Kafka Event Publisher
```

---

# Project Structure

```text
src/main/java/com/cip/payment_gateway_cip

├── controller
├── service
├── repository
├── entity
├── dto
├── enums
├── config
├── security
├── feign
├── kafka
├── exception
```

---

# Database Setup

## Create PostgreSQL Database

```sql
CREATE DATABASE payment_gateway;
```

---

# Application Configuration

Update:

```text
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/payment_gateway
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.kafka.bootstrap-servers=localhost:9092

corebank.url=http://localhost:8080
biller.url=http://localhost:8080
```

---

# Running with Docker

## Start PostgreSQL + Kafka + Zookeeper

```bash
docker compose up -d
```

Check running containers:

```bash
docker ps
```

---

# Run Spring Boot Application

```bash
mvnw spring-boot:run
```

Application runs on:

```text
http://localhost:8080
```

---

# JWT Authentication

## Login

### Endpoint

```http
POST /api/auth/login
```

### Request

```json
{
  "username": "admin",
  "password": "password"
}
```

### Response

```json
{
  "token": "your_jwt_token"
}
```

---

# Payment API

## Create Payment

### Endpoint

```http
POST /api/payments
```

### Headers

```text
Authorization: Bearer <jwt_token>
```

### Request

```json
{
  "orderId": "INV-12345",
  "channel": "MOBILE_BANKING",
  "amount": 250000,
  "account": "1234567890",
  "currency": "IDR",
  "paymentMethod": "VIRTUAL_ACCOUNT"
}
```

---

# Success Response

```json
{
  "transactionId": "uuid",
  "orderId": "INV-12345",
  "status": "SUCCESS",
  "corebankReference": "CB123456789",
  "billerReference": "BILLER987654321"
}
```

---

# Failed Response

```json
{
  "transactionId": "uuid",
  "orderId": "INV-12345",
  "status": "FAILED",
  "message": "Insufficient balance"
}
```

---

# Get Payment Status

## Endpoint

```http
GET /api/payments/{id}
```

### Headers

```text
Authorization: Bearer <jwt_token>
```

---

# Swagger Documentation

Open:

```text
http://localhost:8080/swagger-ui/index.html
```

---

# Kafka

Kafka is used for asynchronous event publishing.

Example event:

```text
Payment Success: INV-12345
```

---

# Docker Services

- PostgreSQL
- Kafka
- Zookeeper

---

# Security

- JWT Authentication
- Stateless Session
- Protected REST Endpoints using Spring Security

---

# Testing

Run tests:

```bash
mvn test
```

---

# Author

Tasha Maulia Sofyan