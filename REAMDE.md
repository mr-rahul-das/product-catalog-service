# Phasezero Catalog Service

A simple Spring Boot backend microservice for managing a product catalog.  
This project is developed as part of the PHASEZERO Backend Java Practical Assignment.  
It focuses on clean structure, proper separation of layers, and correct implementation of REST APIs.

---

## 1. Features

The service provides the following operations:

1. Add a new product  
2. List all products  
3. Search products by name (case-insensitive)  
4. Filter products by category  
5. Sort products by price (ascending)  
6. Calculate total inventory value  

All core business rules and validations are enforced.

---

## 2. Tech Stack

- Java 17  
- Spring Boot  
- Maven  
- PostgreSQL  
- JPA/Hibernate  
- Postman (for testing)

---

## 3. Layer Responsibilities

- Controller: Handles HTTP requests  
- Service: Business logic + validations  
- Repository: Database interaction  
- Model: JPA entity  
- Exception: Custom errors + global handler  

---

## 4. Database Configuration

Update your PostgreSQL credentials inside:

src/main/resources/application.properties


spring.application.name=PhaseZeroProject

spring.datasource.url=jdbc:postgresql://localhost:5432/phasezero
spring.datasource.username=postgres
spring.datasource.password=123
spring.datasource.driver-class-name=org.postgresql.Driver
server.port=9090

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect


Create the database before running:

CREATE DATABASE phasezero;

---

## 5. How to Build & Run

### Prerequisites
- JDK 17+
- PostgreSQL installed and running  
- Eclipse STS or any IDE  
- Maven installed  

### Run using Maven
mvn clean install  
mvn spring-boot:run  

App starts at:
http://localhost:9090

---

## 6. Data Model

### Product Entity Fields
- id (int) – Primary key  
- partNumber (String) – Unique  
- partName (String) – Stored in lowercase  
- category (String) – Category of product  
- price (double) – Must be >= 0  
- stock (int) – Must be >= 0  

### Business Rules
- No duplicate partNumber  
- partName normalized to lowercase  
- price cannot be negative  
- stock cannot be negative  

---

## 7. REST API Endpoints

### 1) Add Product
POST /products  

Body example:
{
  "partNumber": "P1001",
  "partName": "Hydraulic Filter",
  "category": "Filters",
  "price": 500,
  "stock": 10
}

---

### 2) List All Products
GET /products

---

### 3) Search by Name
GET /products/search?text=filter

---

### 4) Filter by Category
GET /products/filter?category=Filters

---

### 5) Sort by Price
GET /products/price

---

### 6) Total Inventory Value
GET /products/inventory/value

---

## 8. Validation & Error Handling

Handled using GlobalExceptionHandler.

Error cases:

- 409 CONFLICT → "partNumber already exists"  
- 400 BAD REQUEST → "price and stock cannot be negative"  
- 400 BAD REQUEST → Missing or invalid fields  

---

## 9. Testing With Postman

Sample URLs:
- POST -> http://localhost:9090/products  
- GET -> http://localhost:9090/products  
- GET -> http://localhost:9090/products/search?text=filter  
- GET -> http://localhost:9090/products/filter?category=Filters  
- GET -> http://localhost:9090/products/price  
- GET -> http://localhost:9090/products/inventory/value  

---

## 10. Assumptions & Limitations

- Using PostgreSQL for persistence  
- No update/delete endpoints 
- Input validation is done in service layer  
- No pagination implemented  

---