# Smart Hospital & Lab Report Portal

A robust, enterprise-grade Spring Boot RESTful backend application built using **Layered Architecture**, **Spring Data JPA**, and **MySQL** relational database persistence. The system provides Smart Appointment Conflict Detection, Automated Pharmacy Inventory & Billing Management via Spring Transactions, and Real-Time Low-Stock & Expiry Alerts.

---

## 📑 Project Title & Synopsis
* **Project Title:** Smart Hospital & Lab Report Portal
* **Domain:** HealthTech / Java Full Stack & Backend Engineering

### Synopsis
Manual hospital appointment scheduling and pharmacy billing often lead to doctor slot double-bookings, dispensing expired medicines, and inaccurate stock tracking. The **Smart Hospital & Lab Report Portal** solves these operational bottlenecks by providing a centralized REST API backend.

The system allows administrators and staff to manage doctors, patients, appointments, pharmacy stock, and diagnostic lab reports seamlessly. Built using Spring Boot layered design patterns, the system enforces relational integrity through JPA entity mappings (`@ManyToOne`, `@OneToOne`) and guarantees safe inventory deduction and billing using atomic `@Transactional` operations.

---

## ❓ Problem Statement
* **Appointment Overbooking:** Manual scheduling lacks real-time slot validation, causing multiple patients to be booked for the same doctor at the same date and time.
* **Pharmacy Stock & Expiry Risks:** Without automated validation, expired medicines may be prescribed or stock levels may drop unnoticed until complete depletion.
* **Manual Billing Errors:** Calculating medicine costs manually across multiple prescribed items leads to human errors and billing delays.
* **Disconnected Lab Tracking:** Lack of centralized status tracking makes it difficult to monitor pending and completed diagnostic lab reports.

---

## 🛠️ Technologies Used
* **Java (JDK 17+):** Core object-oriented programming language powering backend services.
* **Spring Boot (Web & Data JPA):** Framework for building RESTful APIs and automating ORM persistence.
* **MySQL Database:** Relational database storing persistent tables (`doctors`, `patients`, `appointments`, `medicines`, `prescriptions`).
* **Maven:** Dependency management and build automation tool (`spring-boot-starter-webmvc`, `spring-boot-starter-data-jpa`, `mysql-connector-j`).
* **Postman:** API testing client used to validate endpoints and JSON payloads.
* **Eclipse IDE:** Integrated Development Environment used for coding, debugging, and execution.

---

## ✨ Features of the Project
* **Doctor & Patient Management:**
  * Register new doctors with specialization and consultation fees, and search doctors by specialization.
  * Maintain comprehensive patient profiles including blood group and medical history.
* **Smart Slot Conflict Detection:**
  * Automatically checks existing active bookings before confirming an appointment (`existsByDoctorIdAndAppointmentDateAndTimeSlotAndStatusNot`), blocking double-bookings with a clean error response.
* **Atomic Prescription & Auto-Billing Engine (`@Transactional`):**
  * Validates medicine existence, expiry date, and available stock before generating a prescription.
  * Automatically deducts prescribed quantities from pharmacy inventory, calculates the total medicine bill, and rolls back the entire transaction if any check fails.
* **Automated Inventory Alert System:**
  * Dedicated alert endpoint (`/api/pharmacy/alerts`) that flags low-stock medicines (`stock < 10`) and medicines expiring within the next 30 days.
* **Diagnostic Lab Report Tracking:**
  * Links recommended lab tests directly to patient prescriptions and tracks status transitions (`PENDING`, `COMPLETED`, `NOT_REQUIRED`).
* **Global Exception Handling:**
  * Uses `@RestControllerAdvice` and custom `HospitalException` to return structured JSON error responses with timestamps and HTTP status codes.

---

## 📐 Project Architecture & Flow
The application follows a clean **Layered Architecture Pattern**:

    Client / Postman (JSON Request)
           ➔ Controller Layer (@RestController)
           ➔ Service Layer (@Service & @Transactional Business Logic)
           ➔ Repository Layer (Spring Data JPA Interfaces)
           ➔ MySQL Database (smart_hospital_db)

---

## 📂 Project Structure

    com.hospital.portal/
    ├── controller/      # REST API Endpoints (DoctorPatient, Appointment, Pharmacy, Prescription)
    ├── service/         # Core Business Logic & Transaction Management
    ├── repository/      # Spring Data JPA Interfaces & Custom Query Methods
    ├── entity/          # JPA Database Entities (Doctor, Patient, Appointment, Medicine, Prescription)
    ├── dto/             # Data Transfer Objects (AppointmentRequest, PrescriptionRequest)
    ├── exception/       # Custom HospitalException & GlobalExceptionHandler
    └── SmartHospitalPortalApplication.java  # Main Spring Boot Entry Point

---

## 🗄️ Database Setup (MySQL Configuration)
Spring Boot automatically generates the database and relational tables via Hibernate (`spring.jpa.hibernate.ddl-auto=update`). Ensure MySQL Server is running and configure `src/main/resources/application.properties`:

    spring.application.name=smart-hospital-portal

    # MySQL Database Connection
    spring.datasource.url=jdbc:mysql://localhost:3306/smart_hospital_db?createDatabaseIfNotExist=true
    spring.datasource.username=root
    spring.datasource.password=YOUR_MYSQL_PASSWORD

    # JPA & Hibernate Settings
    spring.jpa.hibernate.ddl-auto=update
    spring.jpa.show-sql=true
    spring.jpa.properties.hibernate.format_sql=true

---

## 💻 How to Run the Project
1. **Clone or Import Project:** Open `smart-hospital-portal` as an Existing Maven Project in Eclipse IDE.
2. **Database Configuration:** Update your MySQL username and password in `src/main/resources/application.properties`.
3. **Run Application:** Right-click `SmartHospitalPortalApplication.java` ➔ **Run As** ➔ **Java Application** (Server starts on `http://localhost:8080`).
4. **Test APIs:** Use Postman to test the REST endpoints:
   * `POST /api/doctors` & `GET /api/doctors`
   * `POST /api/patients` & `GET /api/patients`
   * `POST /api/appointments/book`
   * `POST /api/pharmacy/medicines` & `GET /api/pharmacy/alerts`
   * `POST /api/prescriptions/generate`
   * `PUT /api/prescriptions/{id}/lab-status`

---

## 🖼️ Application Screenshots & Output Flow
1. **Postman API Execution:** Shows JSON request/response flow for appointment slot booking and conflict prevention.
2. **Automated Billing & Stock Deduction:** Demonstrates automatic bill calculation and inventory reduction upon prescription generation.
3. **MySQL Workbench Table Output:** Verifies persisted records across `doctors`, `patients`, `appointments`, `medicines`, and `prescriptions` tables.

---

## 🔮 Future Enhancements
* **Frontend Web Dashboard:** Build a responsive UI using React or HTML/CSS/JavaScript for doctors, pharmacists, and patients.
* **Role-Based Authentication:** Integrate Spring Security with JWT tokens for Admin, Doctor, and Patient logins.
* **PDF Prescription & Invoice Export:** Generate downloadable PDF receipts and lab reports for patients.
* **Automated Reminders:** Send email/SMS notifications for upcoming appointments and low-stock pharmacy alerts.

---

## 🏁 Conclusion
The **Smart Hospital & Lab Report Portal** replaces error-prone manual hospital workflows with a structured, scalable RESTful backend. By combining Spring Boot Layered Architecture, Spring Data JPA relationships, and atomic `@Transactional` operations, the system ensures data consistency, prevents double-bookings, and automates pharmacy inventory and billing management.
