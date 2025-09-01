# Patient Management

A  Spring Boot application to manage patient records with full CRUD functionality and Docker support , I have used Kafka and grpc to handle the requests between different Microservices

---

## 🚀 Features

- RESTful APIs for managing patient data
- CRUD operations: Create, Read, Update, Delete
- Built with Spring Boot and Maven
- Docker support for easy deployment

---

## 🛠️ Technologies Used

- Java
- Spring Boot
- Maven
- Docker

---

## 📦 Requirements

- Java 11+
- Maven
- Docker (optional)

---

# 📬 API Endpoints
| Method | Endpoint           | Description        |
| ------ | ------------------ | ------------------ |
| GET    | /api/patients      | Get all patients   |
| GET    | /api/patients/{id} | Get patient by ID  |
| POST   | /api/patients      | Create new patient |
| PUT    | /api/patients/{id} | Update patient     |
| DELETE | /api/patients/{id} | Delete patient     |
