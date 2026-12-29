# Web Shop REST API

A RESTful e-commerce backend built with **Java**, **Spring Boot**, **Spring JDBC (`JdbcTemplate`)**, and **MySQL**. It supports full CRUD operations for products, customer orders, and order line items, along with JWT-based user authentication.

---

## Prerequisites

* **Java 17+**
* **Maven**
* **MySQL Server** (and MySQL Workbench or CLI)

---

## Setup & Installation

### 1. Database Setup
Run the provided SQL script in your MySQL client to create the `web_shop` database, tables, and initial seed data:


### 2. Configure Database Credentials
Open `src/main/resources/application.properties` and update the datasource username and password to match your local MySQL credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/web_shop
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
```

### 3. Run the Application
Start the Spring Boot server from your IDE or via Maven:

```bash
./mvnw spring-boot:run
```

The API will be available at `http://localhost:8080`.

---

## API Endpoints

| Resource | Methods | Base Path |
| :--- | :--- | :--- |
| **Products** | `GET`, `POST`, `PUT`, `DELETE` | `/api/products` |
| **Orders** | `GET`, `POST`, `PUT`, `DELETE` | `/api/orders` |
| **Order Items** | `GET`, `POST`, `PUT`, `DELETE` | `/api/order-items` |
| **Users** | `GET`, `POST`, `PUT`, `DELETE` | `/api/users` |
