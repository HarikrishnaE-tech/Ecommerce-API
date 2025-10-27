🛍️ Project Title: E-Commerce REST API using Spring Boot
🧾 Project Description

This is a Spring Boot–based E-Commerce REST API that allows users to register, log in, browse products, add items to their cart, and place orders.
The application also includes an Admin panel for managing products and orders.
It uses JWT Authentication for secure user access and implements role-based authorization (Admin vs Customer).

This project demonstrates real-world REST API development skills such as authentication, authorization, exception handling, and pagination.
It follows best practices for layered architecture (Controller → Service → Repository → Entity).

🚀 Features
👤 User Management

User registration and login (JWT Authentication)

Role-based access control (Admin & Customer)

🛒 Product Management

Admin: Create, update, delete, and view products

Customer: View product listings (with pagination & sorting)

🧺 Cart & Orders

Add or remove items from cart

Place and view orders

Automatically calculate total price

⚙️ Additional Features

Global Exception Handling

Swagger UI for API documentation

MySQL database integration

Secure endpoints using Spring Security & JWT

🧠 Concepts Covered

RESTful API design

Spring Security with JWT

Role-based authorization

Pagination & Sorting

Global Exception Handling

Data Validation (using @Valid)

Swagger/OpenAPI documentation

Spring Data JPA

MySQL Integration

🧩 Tech Stack
Layer	Technology
Backend	Java 17, Spring Boot
Security	Spring Security, JWT
Database	MySQL, Spring Data JPA
Documentation	Swagger / OpenAPI
Build Tool	Maven
📂 Folder Structure
EcommerceAPI/
 ┣ 📂 src/main/java/com/example/ecommerce
 ┃ ┣ 📂 controller
 ┃ ┣ 📂 service
 ┃ ┣ 📂 repository
 ┃ ┣ 📂 model
 ┃ ┣ 📂 config
 ┃ ┗ 📂 security
 ┣ 📂 src/main/resources
 ┃ ┣ 📜 application.properties
 ┗ 📜 pom.xml
