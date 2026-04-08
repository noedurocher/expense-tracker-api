# Expense Tracker API

A production-style REST API built with Spring Boot that allows users to securely track their expenses.

## 🚀 Features

* User authentication (Signup/Login)
* JWT-based authorization
* BCrypt password encryption
* CRUD operations for expenses
* User-specific data isolation
* Global exception handling

## 🛠 Tech Stack

* Java
* Spring Boot
* Spring Security
* JWT
* MySQL
* JPA / Hibernate

## 🔐 Authentication Flow

1. User signs up
2. User logs in and receives JWT token
3. Token is used to access protected endpoints

## 📡 API Endpoints

### Auth

* POST /auth/signup
* POST /auth/login

### Expenses

* GET /api/expenses
* POST /api/expenses
* PUT /api/expenses/{id}
* DELETE /api/expenses/{id}

## 🧪 Example Request

POST /auth/login

{
"email": "[test@test.com](mailto:test@test.com)",
"password": "1234"
}

## ▶️ How to Run

1. Clone repo
2. Create MySQL DB: expense_db
3. Update application.properties
4. Run Spring Boot app

## 💡 Future Improvements

* Role-based authorization
* Expense analytics dashboard
* Frontend (React)

---

Built as part of backend engineering practice.
