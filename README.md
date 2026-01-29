# Hospital Management System 🏥

A robust desktop application designed to streamline hospital operations, including patient management, appointment scheduling, billing, and prescription handling. This project was developed as a semester project for **Object-Oriented Programming (OOP)**, demonstrating practical applications of Java Swing, JDBC, and File I/O.

## 📖 Table of Contents
- [About the Project](#-about-the-project)
- [Key Features](#-key-features)
- [System Architecture & OOP Concepts](#-system-architecture--oop-concepts)
- [Technology Stack](#-technology-stack)
- [Installation & Setup](#-installation--setup)
- [Screenshots](#-screenshots)
- [Team](#-team)

## 💡 About the Project
The **Hospital Management System** addresses the inefficiencies of manual healthcare data processing. It provides a centralized platform for doctors and patients to interact securely. The system uses a hybrid data storage approach, utilizing a **Microsoft Access Database** for structured user data and **File Handling (.txt)** for secure, redundant storage of medical prescriptions and billing records.

## 🚀 Key Features

### 👨‍⚕️ Doctor Dashboard
* **Secure Login:** Role-based authentication using database verification.
* **Appointment Management:** View scheduled appointments with filters for date and patient details.
* **Prescription System:** Issue prescriptions which are saved to both the database and local text files for backup.
* **Patient History:** View a comprehensive history of patient interactions and treatments.
* **Billing Confirmation:** Confirm payments to unlock prescription access for patients.

### 🏥 Patient Dashboard
* **Registration & Login:** Secure account creation and access.
* **Book Appointments:** Real-time checking of doctor availability and slot booking.
* **View Medical History:** Access past prescriptions and appointment logs.
* **Billing Status:** View detailed bill summaries and simulate payment processing ("Pay Bill" feature).
* **Conditional Access:** Prescriptions are only viewable after billing is confirmed by the doctor.

## 🏗 System Architecture & OOP Concepts
This project relies heavily on **Object-Oriented Programming** principles to ensure modularity and scalability:

* **Inheritance:** The `Doctor` and `Patient` classes inherit common attributes (Name, Contact, ID) from a parent `Person` class.
* **Encapsulation:** All data fields are private and accessed via getters/setters to ensure data security.
* **Composition:** The `LoginForm` class is composed of the `UserLoginClass`, which manages database connectivity via `ConnectionToDB`.
* **Aggregation:** Dashboards aggregate lists of `Appointment` and `Prescription` objects to display data dynamically.
* **Polymorphism:** utilized in interface implementation and method overriding for button actions and event handling.

## 🛠 Technology Stack
* **Language:** Java (JDK 8+)
* **GUI Framework:** Java Swing (JFrame)
* **IDE:** NetBeans
* **Database:** Microsoft Access (`.accdb`)
* **Connectivity:** JDBC with UCanAccess Driver
* **File Handling:** Java I/O (for local prescription/bill backups)

## 💻 Installation & Setup

1.  **Clone the Repository**
    ```bash
    git clone [https://github.com/yourusername/hospital-management-system.git](https://github.com/yourusername/hospital-management-system.git)
    ```

2.  **Configure Database**
    * Locate the `Hospital.accdb` file in the project directory.
    * Ensure the JDBC connection string in `ConnectionToDB.java` points to the correct path of this file.

3.  **Add Dependencies**
    Ensure the following JARs are added to your project's classpath (required for MS Access connection):
    * `ucanaccess-5.x.x.jar`
    * `commons-lang-2.6.jar`
    * `commons-logging-1.1.3.jar`
    * `hsqldb-2.5.0.jar`
    * `jackcess-3.0.1.jar`

4.  **Run the Application**
    * Run `LoginForm.java` to start the application.

## 📸 Screenshots

| Login Screen | Doctor Dashboard |
|:---:|:---:|
| ![Login Screen](screenshots/login.png) | ![Doctor Dashboard](screenshots/doctor_dashboard.png) |

| Patient Dashboard | Prescription Form |
|:---:|:---:|
| ![Patient Dashboard](screenshots/patient_dashboard.png) | ![Prescription Form](screenshots/prescription.png) |

## 👥 Team

* **Huzaifa Ahmed Siddiqui** (Enrollment: 02-136242-045)
    * *Role:* Database Setup, Login System, Billing Module, Dashboard UI.
* **Ali Asad** (Enrollment: 02-136242-006)
    * *Role:* Backend Architecture, Appointment Booking Module, GUI Refinement.

---
*Developed at Bahria University Karachi Campus (Spring 2025).*
