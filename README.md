# Finance Dashboard Backend

## Overview

This is a backend service for a **Finance Dashboard** application, built with **Spring Boot**. It exposes REST APIs to handle user management, financial records, and generate useful insights like income totals, expense breakdowns, and spending trends.

Access control is handled through a **Role-Based Access Control (RBAC)** model, so different users get different levels of access depending on their role.

---

## Tech Stack

* Java 17
* Spring Boot
* Spring Data JPA
* H2 Database (in-memory)
* Maven
* Swagger (OpenAPI)

---

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/PadmashreeArunprasath/finance-backend.git
cd finance-backend
```

### 2. Start the application

```bash
mvn spring-boot:run
```

### 3. Access points

* Base URL: `http://localhost:8080`
* Swagger UI: `http://localhost:8080/swagger-ui/index.html`

---

## Roles & Permissions

| Role    | What they can do                      |
| ------- | ------------------------------------- |
| VIEWER  | View the dashboard only               |
| ANALYST | View records and the dashboard        |
| ADMIN   | Full access — users and records both  |

Role checks are enforced at the **service layer**, where the user's role is validated before any operation is carried out.

---

## API Reference

### User Management

| Method | Endpoint          | What it does                                                  |
| ------ | ----------------- | ------------------------------------------------------------- |
| POST   | `/api/users`      | Create a new user (Admin only; first user is exempt from auth)|
| GET    | `/api/users`      | Fetch all users                                               |
| GET    | `/api/users/{id}` | Fetch a specific user by ID                                   |
| PUT    | `/api/users/{id}` | Update user details (Admin only)                              |
| DELETE | `/api/users/{id}` | Remove a user (Admin only)                                    |

---

### Financial Records

| Method | Endpoint            | What it does                     |
| ------ | ------------------- | -------------------------------- |
| POST   | `/api/records`      | Add a new record (Admin only)    |
| GET    | `/api/records`      | Retrieve all records             |
| GET    | `/api/records/{id}` | Retrieve a specific record by ID |
| PUT    | `/api/records/{id}` | Edit a record (Admin only)       |
| DELETE | `/api/records/{id}` | Remove a record (Admin only)     |

---

### Dashboard Endpoints

| Endpoint                  | What it returns                          |
| ------------------------- | ---------------------------------------- |
| `/api/dashboard/summary`  | Overall income, expenses, and net balance|
| `/api/dashboard/category` | Totals grouped by category               |
| `/api/dashboard/recent`   | Latest transactions                      |
| `/api/dashboard/monthly`  | Month-by-month spending trends           |

---

### Pagination

```http
GET /api/records/paginated?userId=1&page=0&size=5
```

---

## How Requests Work

Most endpoints expect a `userId` as a query parameter to identify who's making the request.

Example:

```http
GET /api/records?userId=1
```

---

## What's Been Built

*  Full CRUD for Users and Records
*  Role-based access control
*  Dashboard analytics and summaries
*  Input validation with appropriate error responses
*  Paginated record fetching
*  Swagger API documentation

---

## Assumptions

* The dashboard is **shared across all users** — it's not isolated per account
* `userId` is passed in manually as a query parameter since there's no auth system in place
* H2 in-memory database is used for convenience — data won't persist between restarts

---

## Known Trade-offs

*  No authentication layer (JWT or sessions) — kept out intentionally to stay focused on core logic
*  No persistent storage — H2 was chosen for quick setup and ease of testing
*  RBAC is handled manually rather than through Spring Security

The goal was to prioritise **clean API design and business logic** over infrastructure complexity.

---

##  What Could Be Improved

* Introduce JWT-based authentication
* Switch to PostgreSQL for persistent data storage
* Isolate financial data per user account
* Add proper unit and integration test coverage

---

## Author

Padma Shree A

---
