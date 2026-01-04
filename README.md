# 🛒 E-Commerce Platform – Backend (Microservices)

A backend-focused **E-Commerce Platform** built using **Java and Spring Boot**, following a **microservices architecture**.  
The project is designed to simulate a real-world e-commerce system with modular services, secure authentication, and scalable communication between components.

---

## 🚀 Features

- Microservices-based backend architecture
- Centralized API Gateway for request routing
- Service discovery using Eureka Server
- Secure authentication and authorization using Keycloak
- Role-Based Access Control (RBAC)
- RESTful APIs for core e-commerce operations
- Modular services for better scalability and maintainability

---

## 🛠️ Tech Stack

### Backend
- Java  
- Spring Boot  
- Spring Cloud  
- Spring Security  

### Microservices & Security
- Eureka Server (Service Discovery)  
- API Gateway  
- Feign Clients (Inter-service communication)  
- Keycloak (OAuth2, JWT, RBAC)  

### Database
- PostgreSQL / MySQL (service-specific)  
- Hibernate & JPA  

### Tools
- Git & GitHub  
- IntelliJ IDEA  
- Postman  

---

## 📐 Architecture Overview

The system follows a **microservices architecture** with the following components:

- **API Gateway** – Central entry point for all client requests  
- **Service Discovery (Eureka Server)** – Enables dynamic service registration and lookup  
- **Product Service** – Manages product catalog and inventory  
- **User Service** – Handles user details and roles  
- **Order Service** – Manages order placement and tracking  
- **Cart Service** – Handles cart-related operations  
- **Authentication Server (Keycloak)** – Manages authentication and authorization  

Each service is independently deployable and communicates through REST APIs.

---

## 🔐 Authentication & Authorization

- Keycloak is used for centralized authentication
- OAuth2 and JWT tokens secure API access
- Role-Based Access Control (RBAC) ensures authorized operations
- Tokens are validated at the gateway and service levels

---

## 🔄 Inter-Service Communication

- Feign Clients are used for communication between microservices
- Enables loose coupling and clean service interaction
- Improves scalability and maintainability

---

## ▶️ How to Run the Project

### Prerequisites
- Java 17+  
- Maven  
- PostgreSQL / MySQL  
- Keycloak Server  

### Steps

```bash
# Clone the repository
git clone https://github.com/OMM970/Ecommerce-platform.git

# Navigate to individual services and build
mvn clean install

# Start Eureka Server
# Start API Gateway
# Start individual microservices
