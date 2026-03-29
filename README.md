# Employee Leave Management System

## 📌 Project Overview

Employee Leave Management System is a backend application developed using Spring Boot and MySQL. It allows employees to apply for leave and managers to approve or reject requests.

---

## 🚀 Features

* Apply leave (PENDING status)
* View leave requests
* Approve or reject leave
* Validation to prevent duplicate processing

---

## 🛠️ Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* REST APIs
* Postman

---

## ⚙️ API Endpoints

| Method | Endpoint                    | Description            |
| ------ | --------------------------- | ---------------------- |
| GET    | /leave                      | Get all leave requests |
| POST   | /leave                      | Apply leave            |
| GET    | /leave/status/{id}/{status} | Approve/Reject leave   |

---

## 🗄️ Database

* MySQL database used
* Table: `leave_request`

---

## ▶️ How to Run

1. Clone the repository
2. Open in STS
3. Configure MySQL in application.properties
4. Run Spring Boot application
5. Test APIs

---

## 📌 Author

Sathiya Narayanan
