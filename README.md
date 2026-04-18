# 🧺 Laundry Order Management System

A lightweight backend system for managing dry cleaning orders.
Built using Spring Boot with a focus on clean architecture, business logic, and effective use of AI tools.

---

# 🚀 Setup Instructions

## Prerequisites

* Java 17+
* Maven

## Run the Project

```bash
git clone https://github.com/praju026/laundry-order-management.git
cd laundry-order-management
```

Run the application:

```bash
mvn spring-boot:run
```

---

## 🌐 Access

* Application: `http://localhost:8080`
* H2 Console: `http://localhost:8080/h2-console`

### H2 Credentials

```
JDBC URL: jdbc:h2:mem:laundrydb
Username: sa
Password: (leave empty)
```

---

# 📦 Features Implemented

## ✅ Order Management

* Create orders with multiple garments
* Automatic price calculation per garment
* Unique order ID generation

## ✅ Order Status Tracking

* RECEIVED → PROCESSING → READY → DELIVERED
* Update order status via API

## ✅ Order Retrieval

* Fetch all orders
* Filter by:

    * Status
    * Customer name
    * Phone number

## ✅ Billing Logic

* Dynamic total calculation based on item quantity and pricing

## ✅ Dashboard API

Provides:

* Total orders
* Total revenue
* Orders grouped by status

## ⭐ Bonus Feature

* Estimated delivery date based on order status

---
## 🌍 Live Demo
https://laundry-order-management.onrender.com
---

# 🔗 API Endpoints

| Method | Endpoint            | Description                            |
| ------ | ------------------- | -------------------------------------- |
| POST   | /orders             | Create a new order                     |
| GET    | /orders             | Get all orders (with optional filters) |
| PUT    | /orders/{id}/status | Update order status                    |
| GET    | /orders/dashboard   | Get dashboard summary                  |

---
Note: Uses H2 in-memory database, data resets on restart.
---

# 🧠 AI Usage Report

## Tools Used

* ChatGPT
* GitHub Copilot

---

## Where AI Helped

* Generated initial Spring Boot project structure
* Suggested entity relationships (Order ↔ OrderItem)
* Helped design REST APIs
* Assisted with dashboard aggregation using Java Streams
* Provided guidance for DTO layer implementation

---

## Where AI Was Incorrect / Needed Improvement

* Generated tightly coupled entity-based API responses
* Incorrect handling of bidirectional relationships (causing recursion issues)
* Missing proper separation between request and response models
* Default timestamp formatting not suitable for clean API output

---

## Improvements Made

* Introduced DTO layer to decouple API from database entities
* Fixed entity relationships and prevented JSON recursion
* Implemented clean mapping between DTO and Entity
* Formatted timestamps for better API readability
* Optimized dashboard logic using Java Streams
* Added estimated delivery date feature

---

# ⚖️ Tradeoffs

* Used H2 in-memory database for faster setup instead of MySQL
* Did not implement authentication to keep focus on core backend logic
* Minimal UI (API-first approach)

---

# 🔮 Future Improvements

* Add JWT-based authentication
* Integrate persistent database (MySQL/PostgreSQL)
* Build frontend dashboard (React)
* Add search by garment type
* Deploy to cloud platform (Render / AWS / Vercel)

---

# 🏗️ Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* H2 Database
* Maven

---
# 📸 Screenshots

## Create Order API
![Create Order](screenshots/create-order.png)

## Get Orders API
![Get Orders](screenshots/get-orders.png)

## Dashboard API
![Dashboard](screenshots/dashboard.png)

## H2 Database View
![H2 Console](screenshots/h2-console.png)

---

# 📌 Conclusion

This project focuses on building a clean, functional backend system while demonstrating effective use of AI tools in development.
The emphasis was on speed, correctness, and iterative improvement rather than over-engineering.

---
