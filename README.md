# 🧩 Product WebFlux API

A lightweight **Spring WebFlux** API for product management, built with a **reactive and non-blocking** approach.

This project is **educational in nature** and was created to demonstrate modern Spring ecosystem concepts such as **WebFlux**, **R2DBC**, and **reactive programming** with Project Reactor. It is **not a complete or production-ready project**, intentionally keeping the codebase simple and easy to understand.

---

## ☕ Buy me a coffee

If this content was useful, your support makes a real difference and helps me continue sharing knowledge with the community!

[![Buy me a coffee](https://raw.githubusercontent.com/Aruw/Resources/refs/heads/main/buy-me-a-coffe-banner.jpg)](https://buymeacoffee.com/aruw)

---

## ✨ Features

- **PostgreSQL** integration
- Global reactive error handling
- File-based logging configuration
- Functional routing using **RouterFunction**
- Reactive persistence with **Spring Data R2DBC**
- Streaming endpoint using **Server-Sent Events (SSE)**
- Reactive, non-blocking REST API built with **Spring WebFlux**
- Automatic database initialization (`schema.sql` and `data.sql`)

---

## 🛠️ Technologies Used

- Maven
- Lombok
- Java 25
- PostgreSQL
- Spring Boot 4
- Project Reactor
- Spring WebFlux
- Spring Data R2DBC
- Docker & Docker Compose

---

## 📋 Prerequisites

Before running the project, make sure you have:

- **Java 25 or higher**
- **Maven 3.9+**
- **Docker and Docker Compose**

> ℹ️ The PostgreSQL database can be started automatically by Spring Boot using Docker Compose.

---

## ▶️ Running the Project

### 1️⃣ Clone the repository

```bash
git clone https://github.com/Aruw/product.git
cd product
```

### 2️⃣ Run the application

```bash
mvn spring-boot:run
```

The application will start on:

```
http://localhost:8080/product-api
```

---

## 🐳 Database (PostgreSQL via Docker)

This project uses **Spring Boot Docker Compose integration** to automatically start a **PostgreSQL** database when the application runs.

### How it works

- When the application starts, Spring Boot detects the Docker Compose configuration
- A PostgreSQL container is automatically started
- The application connects to the database with no manual configuration
- When the application stops, the container can be stopped automatically

### ⚠️ Requirement

Docker Desktop **must be installed and running** before starting the application.

If Docker is not available, the application will fail to start because the database will not be reachable.

Supported environments:
- Docker Desktop (Windows / macOS)
- Docker Engine (Linux)

---

## 🌐 API Base URL

```
http://localhost:8080/product-api
```

---

## 📦 API Testing (Postman)

A **Postman collection** is included in this repository to help you quickly test and explore the API endpoints.

📄 **Postman Collection:**
[Product - Postman Collection.json](./Product%20-%20Postman%20Collection.json)

You can import this file directly into Postman and start making requests immediately.

---

## 🔗 Available Endpoints

| Method | Endpoint          | Description                     |
|------|-------------------|---------------------------------|
| GET  | `/products`       | Retrieve all products           |
| GET  | `/products/{id}`  | Retrieve product by ID          |
| POST | `/products`       | Create a new product            |
| PUT  | `/products/{id}`  | Update an existing product      |
| DELETE | `/products/{id}`| Delete a product                |
| GET  | `/time`           | Time stream (SSE)               |

---

## ⏱ Streaming Endpoint

The `/time` endpoint demonstrates **Server-Sent Events (SSE)** using reactive programming.

Example response:

```
data: 2025-01-01T12:00:00
data: 2025-01-01T12:00:01
data: 2025-01-01T12:00:02
```

---

## 📁 Project Structure

```
src/main/java/com/aruw/product
├── dto
├── exception
├── handler
├── model
├── repository
├── router
├── utils
└── ProductApplication.java
```

---

## 🤝 Contributing

Pull requests are welcome!  
Feel free to open issues, suggest improvements, or propose new features. 💡

---

## 📜 License

This project is provided for educational and personal use.

---

Enjoy building! 🚀
