# API Gateway Simulation System

## Overview
A comprehensive Spring Boot application that simulates an API Gateway with request routing, logging, validation, and database integration.

## Features
- ✅ Request routing to simulated microservices
- ✅ API Key validation (X-API-KEY header)
- ✅ Comprehensive request/response logging
- ✅ H2 database for log storage
- ✅ Layered architecture (Controller → Service → Repository)
- ✅ Global exception handling
- ✅ Log management with CRUD operations
- ✅ Response time tracking

## Technology Stack
- Java 17
- Spring Boot 3.1.5
- Spring Web MVC
- Spring Data JPA
- H2 Database
- Lombok
- Maven

## API Endpoints

### User Service
- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID

### Order Service
- `GET /api/orders` - Get all orders
- `GET /api/orders/{id}` - Get order by ID

### Product Service
- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID

### Log Management (CRUD Operations)
- `GET /api/logs` - Get all logs
- `GET /api/logs/path?path=/api/users` - Filter logs by path
- `GET /api/logs/method?method=GET` - Filter logs by HTTP method
- `GET /api/logs/status?status=200` - Filter logs by status code
- `GET /api/logs/statistics` - Get log statistics
- `DELETE /api/logs` - Delete all logs

## Setup Instructions

### Prerequisites
- JDK 17 or higher
- Maven 3.6+
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

### Installation

1. **Clone or download the project**

2. **Build the project**
```bash
mvn clean install