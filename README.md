# 📦 Inventory Management System (Full-Stack)

A robust, enterprise-ready CRUD application designed for real-time inventory tracking. This project demonstrates a modern architecture using a **Java 26 (Spring Boot)** REST API and a **React.js** frontend, integrated with a **PostgreSQL** database.

## 🖥️ Project Preview
![Inventory System Screenshot](./screenshot.png)

---

## 🚀 Tech Stack

### Backend
- **Language:** Java 26 (OpenJDK)
- **Framework:** Spring Boot 4.0.5
- **Persistence:** Spring Data JPA / Hibernate
- **Database:** PostgreSQL 18.3
- **Build Tool:** Maven

### Frontend
- **Library:** React.js
- **API Client:** Axios
- **Styling:** Modern CSS (Responsive Design)

---

## 🛠️ Key Features

- **Inventory Dashboard:** Centralized view of all products including ID, Name, Price (₹), and Quantity in Bags.
- **Real-Time CRUD Operations:**
  - **Create:** Register new inventory items with instant database persistence.
  - **Read:** Fetch live data from the PostgreSQL database using RESTful endpoints.
  - **Update:** Modify existing product details via a reactive, pre-filled state.
  - **Delete:** Safely remove discontinued products from the system.
- **Cross-Origin Resource Sharing (CORS):** Fully configured for secure communication between the local React server and the Spring Boot API.
- **Automated Schema Management:** Uses Hibernate's `update` strategy to synchronize Java entity models with database tables.

---

## 📂 Project Structure

```text
Inventory-Project/
├── backend/               # Spring Boot Application (Java 26)
├── frontend/              # React Application (JavaScript)
├── screenshot.png         # Project UI Preview Image
└── README.md              # Project Documentation
