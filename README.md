# 🏥 Hospital Management System

A RESTful API-based Hospital Management System built with **Spring Boot** and **PostgreSQL**. It manages Patients, Doctors, and Appointments efficiently.

---

## 🚀 Tech Stack

| Technology | Details |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 4.0.6 |
| Database | PostgreSQL |
| ORM | Spring Data JPA (Hibernate) |
| Validation | Jakarta Bean Validation |
| Build Tool | Maven |
| Other | Lombok |

---

## 📁 Project Structure

```
HospitalManagementSystem/
├── src/
│   └── main/
│       ├── java/com/HospitalManagementSystem/
│       │   ├── controller/
│       │   │   ├── PatientController.java
│       │   │   ├── DoctorController.java
│       │   │   └── AppointmentController.java
│       │   ├── entity/
│       │   │   ├── Patient.java
│       │   │   ├── Doctor.java
│       │   │   └── Appointment.java
│       │   ├── repository/
│       │   │   ├── PatientRepository.java
│       │   │   ├── DoctorRepository.java
│       │   │   └── AppointmentRepository.java
│       │   ├── service/
│       │   │   ├── PatientService.java
│       │   │   ├── DoctorService.java
│       │   │   └── AppointmentService.java
│       │   └── exception/
│       │       └── GlobalExceptionHandler.java
│       └── resources/
│           └── application.properties
└── pom.xml
```

---

## ✨ Features

### 👤 Patient Management
- Add new patient with validation (name, age, gender, disease, phone)
- Get all patients
- Get patient by ID
- Update patient details
- Delete patient

### 🩺 Doctor Management
- Add new doctor (name, specialization, experience, phone)
- Get all doctors

### 📅 Appointment Management
- Book new appointment
- Get all appointments
- Update appointment status
- Cancel appointment

---

## 🔗 API Endpoints

### Patient APIs
| Method | Endpoint | Description |
|---|---|---|
| POST | `/patients` | Add new patient |
| GET | `/patients` | Get all patients |
| GET | `/patients/{id}` | Get patient by ID |
| PUT | `/patients/{id}` | Update patient |
| DELETE | `/patients/{id}` | Delete patient |

### Doctor APIs
| Method | Endpoint | Description |
|---|---|---|
| POST | `/doctors` | Add new doctor |
| GET | `/doctors` | Get all doctors |

### Appointment APIs
| Method | Endpoint | Description |
|---|---|---|
| POST | `/appointments` | Book appointment |
| GET | `/appointments` | Get all appointments |
| PUT | `/appointments/{id}/status` | Update appointment status |
| PUT | `/appointments/{id}/cancel` | Cancel appointment |

---

## ⚙️ Setup & Run

### Prerequisites
- Java 21
- Maven
- PostgreSQL

### Step 1 — PostgreSQL Database Setup

```sql
CREATE DATABASE hospital_db;
```

### Step 2 — Configure `application.properties`

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/hospital_db
spring.datasource.username=postgres
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
server.port=8080
```

### Step 3 — Build & Run

```bash
cd HospitalManagementSystem
mvn clean install
mvn spring-boot:run
```

App will start at: `http://localhost:8080`

---

## 📌 Sample Request (Postman)

### Add Patient
```json
POST /patients
{
  "name": "Rahul Sharma",
  "age": 25,
  "gender": "Male",
  "disease": "Fever",
  "phone": "9876543210"
}
```

### Add Doctor
```json
POST /doctors
{
  "name": "Dr. Amit Kumar",
  "specialization": "Cardiologist",
  "experience": 10,
  "phone": "9812345678"
}
```

### Book Appointment
```json
POST /appointments
{
  "appointmentDate": "2026-06-10",
  "appointmentTime": "10:30 AM",
  "status": "SCHEDULED",
  "patient": { "id": 1 },
  "doctor": { "id": 1 }
}
```

---

## 👨‍💻 Author

**Amarjeet**
- GitHub: [@amarjeet](https://github.com/amarjeet)

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
