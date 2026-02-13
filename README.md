# 🚀 Smart Conference Room Booking System

---

## ✨ Project Overview

A **Spring Boot based enterprise-ready backend system** that enables organizations to:

 Manage Employees
 
 Manage Conference Rooms
 
 Book Rooms
 
 Approve / Reject Bookings
 
 Track Room Availability
 
 Import Employees via CSV


Built using layered architecture:

```
Controller → Service → Repository → Database
```

---

## 🧭 System Workflow

### 🟢 Step 1: Employee Import

Employees are uploaded via **CSV API**.

```
CSV → Controller → Service → Repository → MySQL
```

### 🟣 Step 2: Room Creation

Rooms are created with:

* Name
* Capacity
* Location

### 🔵 Step 3: Booking

Employees can book rooms for a time slot.

```
Employee → Booking → Room → Time Slot
```

### 🟠 Step 4: Approval Flow

Manager approves or rejects booking.

```
Booking → Approval → Status Update
```

### 🟡 Step 5: Availability Tracking

Check which rooms are free.

---

## 🏗️ Architecture

```
Controller  → Handles API
Service     → Business Logic
Repository  → Database Access
Entity      → DB Mapping
DTO         → Response Objects
```

---

## 📸 Application Screens

### Database Schema

<img width="860" height="761" alt="Screenshot 2026-02-14 011009" src="https://github.com/user-attachments/assets/11418724-2f66-427f-a266-e3276e2e24d4" />

### Swagger-UI

<img width="1857" height="829" alt="Screenshot 2026-02-14 005436" src="https://github.com/user-attachments/assets/3d976f6a-264d-414c-a87f-c3c1ffe85951" />


<img width="1752" height="872" alt="Screenshot 2026-02-14 005504" src="https://github.com/user-attachments/assets/322a378b-1f10-4c0b-8ddd-f8e78ca97501" />




## 🔗 Key APIs

### 👤 Employee

```
POST /api/employees/import
GET  /api/employees
```

### 🏢 Room

```
POST /api/rooms
GET  /api/rooms/availability
```

### 📅 Booking

```
POST /api/bookings
PUT  /api/bookings/{id}/cancel
GET  /api/bookings/employee/{employeeId}
```

### ✅ Approval

```
POST /api/approvals/{bookingId}
```

---

## 📂 CSV Sample (Employee Import)

```
name,email,employeeCode,departmentId
Rahul,rahul@test.com,E101,1
Priya,priya@test.com,E102,2
Amit,amit@test.com,E103,1
Sneha,sneha@test.com,E104,3
```

---

## 🛠️ Tech Stack

* ☕ Spring Boot
* 🗄️ MySQL
* 🔁 JPA / Hibernate
* 📦 Maven
* 📬 Postman

---

## 🎯 Business Flow

```
Employee → Books Room → Approval → Room Status Updated
```

---

## 📌 Future Scope

* Swagger UI
* Email Notification
* Role Based Access
* Calendar Sync

---

## ⭐ Author

Built as a backend enterprise workflow system.
