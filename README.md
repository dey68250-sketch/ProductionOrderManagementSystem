# Production Order Management System

A backend-based Production Order Management System built using Java, Spring Boot, Spring Data JPA, and MySQL.

This project focuses on managing products, inventory, customer orders, and payment processing with reliability and data consistency.

## 🚀 Features

- **Product Management:** Create, retrieve, update, and delete products.
- **Inventory Management:** Automatically deduct and restore product stock.
- **Order Management:** Create orders and manage order statuses.
- **Payment Processing:** Handle payment success and failure scenarios.
- **Idempotency:** Prevent duplicate payment processing using idempotency keys.
- **Concurrency Control:** Use pessimistic locking to prevent overselling.
- **Circuit Breaker:** Implement fault tolerance using Resilience4j.
- **Exception Handling:** Handle application errors appropriately.
- **Transaction Management:** Maintain data consistency using database transactions.

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Application framework |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| MySQL | Relational database |
| Maven | Dependency management |
| Lombok | Reduce boilerplate code |
| Resilience4j | Circuit Breaker |
| Postman | API testing |
| JUnit & Mockito | Unit testing |

## 🏗️ Project Architecture

The application follows a layered architecture:

```text
ProductionOrderSystem
│
├── controller
│   ├── ProductController
│   ├── OrderController
│   └── PaymentController
│
├── service
│   ├── ProductService
│   ├── OrderService
│   └── PaymentService
│
├── repository
│
├── entity
│
├── dto
│   ├── request
│   └── response
│
├── exception
│
├── Enum
│
└── ProductionOrderSystemApplication
```

## ⚙️ Getting Started

### Prerequisites

- Java 24
- Maven
- MySQL 8+
- IntelliJ IDEA (recommended)

### 1. Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### 2. Create MySQL Database

```sql
CREATE DATABASE production_order_system;
```

### 3. Configure Environment Variables

Set the following environment variables before running the application:

| Variable | Example |
|---|---|
| DB_URL | jdbc:mysql://localhost:3306/production_order_system |
| DB_USERNAME | root |
| DB_PASSWORD | Your MySQL password |

In `application.properties`:

```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```

### 4. Run the Application

Using Maven:

```bash
mvn spring-boot:run
```

Or run `ProductionOrderSystemApplication.java` from IntelliJ IDEA.

## 🔐 Important Security Note

Never commit database passwords, API keys, or other sensitive credentials to GitHub.

Configure sensitive values through environment variables.

## 🧪 Testing

API endpoints were tested using Postman. Unit testing was performed using JUnit and Mockito.

## 🔮 Future Improvements

- Docker and Docker Compose integration
- Application deployment
- API documentation using Swagger/OpenAPI
- Further integration and concurrency testing

## 👨‍💻 Author

**Dipankar Dey**

Java Backend Developer | Spring Boot | MySQL

---

⭐ If you find this project interesting, feel free to explore the repository and share feedback.
