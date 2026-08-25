# E-Commerce REST API - Backend

Production-ready backend REST API for an E-Commerce platform built with **Java 17+ (Spring Boot 3.2.x)**, **Spring Security 6**, **JWT Authentication (JJWT 0.12.x)**, **MySQL**, **Spring Data JPA / Hibernate**, and **Swagger/OpenAPI 3**.

---

## 🛠️ Tech Stack & Architecture

- **Language:** Java 17+ (fully compatible through JDK 25)
- **Framework:** Spring Boot 3.2.3
- **Security:** Spring Security 6 + Stateless JWT Bearer Filter + BCrypt Password Encoding
- **Database / ORM:** MySQL 8.x + Spring Data JPA + Hibernate
- **Documentation:** Swagger / OpenAPI 3 (`springdoc-openapi-starter-webmvc-ui:2.3.0`)
- **Build Tool:** Maven

### Layered Architecture
```
Controller ──> Service (Interfaces & Implementations) ──> Repository ──> MySQL Database
```

---

## 🚀 Getting Started

### 1. Database Setup
Open MySQL Workbench, phpMyAdmin, or the MySQL CLI and run:

```sql
CREATE DATABASE ecommerce_db;
```

### 2. Configure Database Credentials
Open [`src/main/resources/application.properties`](file:///C:/Users/srila/.gemini/antigravity-ide/scratch/ecommerce-api/src/main/resources/application.properties) and update your MySQL username/password:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

### 3. Run the Application
Open a terminal in the project root:

```bash
mvn clean spring-boot:run
```

---

## 📖 Swagger / OpenAPI Documentation

Once the application is running, access Swagger UI at:

👉 **[http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)**

---

## 🔑 Default Administrator Account

The application initializes a default Admin account on startup (`DataInitializer`):

- **Email:** `admin@example.com`
- **Password:** `Admin@123`
- **Role:** `ROLE_ADMIN`

---

## 🧪 Recommended Step-by-Step Testing Flow

1. **Start Application** (`mvn spring-boot:run`).
2. **Open Swagger UI** at `http://localhost:8080/swagger-ui/index.html`.
3. **Login as Admin**:
   - `POST /api/auth/login` with `{"email": "admin@example.com", "password": "Admin@123"}`.
   - Copy the JWT token from the response.
4. **Authorize Swagger**:
   - Click the green **Authorize** button at the top right of Swagger UI.
   - Enter `Bearer <your_token>` and click Authorize.
5. **Create Category (Admin)**:
   - `POST /api/categories` with `{"name": "Electronics", "description": "Gadgets & Devices"}`.
6. **Create Product (Admin)**:
   - `POST /api/products` with `{"name": "Wireless Headphones", "description": "Noise cancelling", "price": 99.99, "stockQuantity": 50, "categoryId": 1}`.
7. **Register Customer**:
   - `POST /api/auth/register` with `{"name": "Srija", "email": "srija@example.com", "password": "password123"}`.
   - Copy the customer JWT token and re-authorize Swagger with the customer token.
8. **Browse Products (Public/Customer)**:
   - `GET /api/products?page=0&size=10&sortBy=price&direction=asc`.
9. **Add Item to Cart (Customer)**:
   - `POST /api/cart/items` with `{"productId": 1, "quantity": 2}`.
10. **Place Order (Customer)**:
    - `POST /api/orders` (atomically verifies inventory, reduces stock, creates order & items, and empties cart).
11. **View Orders (Customer)**:
    - `GET /api/orders/my-orders`.
12. **Update Order Status (Admin)**:
    - Authorize with Admin token -> `PUT /api/orders/1/status` with `{"orderStatus": "SHIPPED"}`.
