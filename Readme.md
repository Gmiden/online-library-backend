# 📚 Online Book Store

This is a **full-stack web application** built using **Spring Boot** (Backend) and **React** (Frontend). It allows users to browse books, manage their carts, and complete purchases.

---

## 🚀 Getting Started

This guide will help you set up and run the application on your local machine.

---

## 🛠️ Prerequisites

Ensure you have the following installed before proceeding:

### **Backend Requirements**
- **Java 17 or later** 👉 [Download](https://adoptium.net/)
- **Maven 3.6+** 👉 [Download](https://maven.apache.org/download.cgi)
- **PostgreSQL (or H2 for local dev)** 👉 [Download](https://www.postgresql.org/)
- **Git** 👉 [Download](https://git-scm.com/)

### **Frontend Requirements**
- **Node.js** (v16 or later) 👉 [Download](https://nodejs.org/)
- **npm** (v8 or later) 👉 Comes with Node.js

---

# 📥 Installation

## 🖥️ Backend (Spring Boot)

### **1️⃣ Clone the Repository**
```bash

### **1️⃣ Configure the database**

Start PostgreSQL and create a database manually:
``sql
CREATE DATABASE book_store;
Update src/main/resources/application.properties:
arduino
Copy
Edit
spring.datasource.url=jdbc:postgresql://localhost:5432/book_store
spring.datasource.username=your_db_username
spring.datasource.password=your_db_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
Option 2: H2 (For Local Development)
If you prefer an in-memory database for quick setup, use H2:

arduino
Copy
Edit
spring.datasource.url=jdbc:h2:mem:book_store
spring.datasource.driverClassName=org.h2.Driver
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.h2.console.enabled=true
▶️ Running the Application
3️⃣ Build the Backend
bash
Copy
Edit
mvn clean install
4️⃣ Run the Spring Boot Server
bash
Copy
Edit
mvn spring-boot:run
The backend API should now be running at http://localhost:8080