# Hospital Appointment System

A simple Hospital Appointment Management System built using **Java, Spring Boot, Spring Data JPA, and MySQL**. The application provides REST APIs for patient registration and appointment booking, with validation to prevent duplicate appointments.

## Technologies Used

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL
- Maven
- Postman (API testing)

## Features

1. Register new patients.
2. Retrieve all registered patients.
3. Book appointments for registered patients.
4. Prevent duplicate appointments for the same doctor, date, and time.
5. Retrieve appointment details using an appointment ID.
6. Handle invalid appointment IDs with meaningful error messages.
7. Handle duplicate appointment requests with meaningful exception messages.

## Project Structure

```text
hospital-appointment-system/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/hospital/
│       │       ├── controller/
│       │       ├── entity/
│       │       ├── exception/
│       │       ├── repository/
│       │       ├── service/
│       │       └── HospitalAppointmentSystemApplication.java
│       │
│       └── resources/
│           └── application.properties
│
├── .gitignore
├── pom.xml
└── README.md
```

## Database Configuration

### 1. Create the database

Open MySQL Workbench or the MySQL command line and execute:

```sql
CREATE DATABASE hospital_appointment_db;
```

### 2. Configure database credentials

Open:

`src/main/resources/application.properties`

Configure your MySQL connection:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hospital_appointment_db
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace `YOUR_MYSQL_PASSWORD` with your local MySQL password.

## How to Run the Application

### Prerequisites

- Java 21
- Maven 3.9+
- MySQL Server
- IntelliJ IDEA or Spring Tool Suite

### Steps

1. Clone the repository:

```bash
git clone https://github.com/Anku55/hospital-appointment-system.git
```

2. Navigate to the project directory:

```bash
cd hospital-appointment-system
```

3. Configure your MySQL database credentials in `application.properties`.

4. Run the application:

```bash
mvn spring-boot:run
```

Alternatively, run `HospitalAppointmentSystemApplication.java` directly from IntelliJ IDEA.

The application starts at:

```text
http://localhost:8080
```

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/patients` | Register a patient |
| GET | `/patients` | Retrieve all patients |
| POST | `/appointments` | Book an appointment |
| GET | `/appointments/{id}` | Retrieve appointment by ID |

## Testing with Postman

### 1. Register a Patient

**Method:** `POST`

**URL:**
```text
http://localhost:8080/patients
```

**Body → raw → JSON**

```json
{
    "name": "Aman Sharma",
    "email": "aman@gmail.com",
    "phone": "9876543210"
}
```

### 2. Retrieve All Patients

**Method:** `GET`

**URL:**
```text
http://localhost:8080/patients
```

### 3. Book an Appointment

**Method:** `POST`

**URL:**
```text
http://localhost:8080/appointments
```

Add the following parameters under the **Params** tab:

| Key | Example Value |
|---|---|
| patientId | 1 |
| doctorName | Dr. Sharma |
| date | 2027-01-15 |
| time | 10:30 |

Use an existing patient ID and a valid appointment date and time.

### 4. Retrieve Appointment by ID

**Method:** `GET`

**URL:**
```text
http://localhost:8080/appointments/1
```

### 5. Test Invalid Appointment ID

**Method:** `GET`

**URL:**
```text
http://localhost:8080/appointments/9999
```

**Expected Status:** `404 Not Found`

**Example Response:**

```json
{
    "message": "Appointment not found with ID: 9999"
}
```

### 6. Test Duplicate Appointment

Send the same appointment booking request twice using the same doctor name, date, and time.

**Expected Status on Second Request:** `409 Conflict`

**Example Response:**

```json
{
    "message": "This doctor already has an appointment at the selected date and time."
}
```


**Developed using Java Spring Boot and MySQL.**