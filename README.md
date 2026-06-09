# IT1214-Student-Grade-System

A Java-based console application developed for a private educational institute to transition from manual paper and spreadsheet records into a digital Student Grade Management System. This project demonstrates core Object-Oriented Programming (OOP) architectures alongside structured version control best practices.

## 🚀 System Features

The application presents a user-friendly command-line interface (CLI) for teachers to execute the following core tasks:
1. **Add New Student Records:** Captures and stores unique student IDs, names, and academic marks. Includes safety checks for duplicates and score boundaries (0-100).
2. **View All Records:** Outputs a cleanly structured, tabular format overview of all recorded student records.
3. **Search by Student ID:** Instantly checks the index for a precise, case-insensitive ID match to locate specific student profiles.
4. **Calculate Class Average:** Dynamically processes all recorded students to calculate the sum metrics and show an overall class average.

---

## 🛠️ Object-Oriented Programming (OOP) Principles Applied

- **Encapsulation:** The fields inside `Student.java` (`studentId`, `name`, `marks`) are declared `private` to safeguard structural data integrity. They can only be accessed or modified via safe, explicit `public` getters and setters.
- **Separation of Concerns:** The workflow separates data representations from business logic:
  - `Student.java`: Acts as the Blueprint/Model class containing object characteristics.
  - `GradeManagementSystem.java`: Manages data collections (`ArrayList`), validation layers, and operational state loops.

---

## 📋 Requirements & Prerequisites

* **Java Development Kit (JDK):** Version 8 or newer installed on your local operating environment.
* **Git:** Configured on your machine to manage submission pushes.

---

## 💻 Running the Project Locally

Follow these terminal instructions to execute the program locally on your machine:

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/YOUR_GITHUB_USERNAME/IT1214-Student-Grade-System.git](https://github.com/YOUR_GITHUB_USERNAME/IT1214-Student-Grade-System.git)
   cd IT1214-Student-Grade-System