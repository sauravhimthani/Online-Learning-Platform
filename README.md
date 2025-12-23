# 🎓 Online Learning Platform (LMS)

A **full-stack Online Learning Platform** built using **Spring Boot**, **Thymeleaf**, and **MySQL**, designed to replicate real-world Learning Management System (LMS) functionality with **secure authentication**, **role-based access**, and **course enrollment management**.

This project demonstrates strong backend fundamentals, Spring Security expertise, and clean MVC architecture.

---

## 🚀 Features

### 👥 User & Authentication
- User registration with **server-side validation**
- Secure login & logout using **Spring Security**
- Password encryption using **BCrypt**
- Profile update with safe **email change handling**
- Session refresh after profile updates (no forced logout)

---

### 🔐 Role-Based Access Control
- **STUDENT**
  - Browse courses
  - Enroll in courses
  - View enrolled courses
- **INSTRUCTOR**
  - Create, edit, and delete courses
  - View their own courses
- **ADMIN**
  - Admin dashboard
  - Create new admins (restricted to admins only)
  - Manage users and courses

---

### 📚 Course & Enrollment Management
- Instructor-managed course CRUD
- Student enrollment system
- Prevention of duplicate enrollments using:
  - Backend validation
  - Database-level unique constraints
- User-friendly feedback:
  - Disabled enroll button if already enrolled
  - Per-course success/error messages

---

### 🎨 UI & UX
- Server-side rendering with **Thymeleaf**
- Bootstrap-based responsive UI
- Field-level form validation errors
- Flash messages for success & error feedback
- Reusable UI fragments (navbar, alerts)

---

## 🛠️ Tech Stack

|   Layer    | Technology                 |
|------------|----------------------------|
| Backend    | Java, Spring Boot          |
| Security   | Spring Security, BCrypt    |
| Frontend   | Thymeleaf, HTML, Bootstrap |
| Database   | MySQL                      |
| ORM        | Spring Data JPA (Hibernate)|
| Build Tool | Maven                      |

---

## 🏗️ Architecture
- MVC layered architecture (Controller → Service → Repository)
- DTO-based validation
- Secure session handling
- Role-based URL and method-level security
- Clean separation of concerns

---

## 🧪 Validations & Security Highlights
- Bean Validation (`@NotBlank`, `@Email`, `@Size`)
- Custom validation for duplicate email registration
- CSRF-aware logout handling
- Authentication refresh after email update
- Admin-only protected endpoints

---

## ▶️ How to Run the Project

### Prerequisites
- Java 17+
- MySQL
- Maven

### Steps
1. Clone the repository:
   ```bash
   git clone https://github.com/your-username/online-learning-platform.git
