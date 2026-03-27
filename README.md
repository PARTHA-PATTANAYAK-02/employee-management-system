# Employee Management System (Java + JDBC + MySQL)

## 📌 Overview

This is a console-based Employee Management System built using Core Java, JDBC, and MySQL. The application allows users to perform full CRUD (Create, Read, Update, Delete) operations on employee records with persistent database storage.

---

## 🚀 Features

- Add Employee
- View All Employees
- Update Employee Details
- Delete Employee
- Search Employee by ID
- Input validation for user-friendly interaction
- Exception handling for robust performance

---

## 🛠️ Technologies Used

- Java (Core Java, OOP)
- JDBC (Java Database Connectivity)
- MySQL (Database)
- SQL (CRUD operations)

---

## 🧩 Project Structure

employee-management-system/
├── Main.java
├── Employee.java
├── DBConnection.java
├── mysql-connector-j-9.6.0.jar

---

## ⚙️ How to Run

1. Clone the repository:
   git clone https://github.com/PARTHA-PATTANAYAK-02/employee-management-system.git

2. Navigate to project folder:
   cd employee-management-system-java

3. Compile the project:
   javac -cp ".;mysql-connector-j-9.6.0.jar" \*.java

4. Run the project:
   java -cp ".;mysql-connector-j-9.6.0.jar" Main

---

## 🗄️ Database Setup

Run the following SQL queries in MySQL:

CREATE DATABASE employee_db;

USE employee_db;

CREATE TABLE employees (
id INT PRIMARY KEY,
name VARCHAR(100),
salary DOUBLE
);

---

## 🔐 Security Note

Database credentials are not hardcoded. The application securely takes the database password as runtime input to avoid exposing sensitive information.

---

## 🎯 Learning Outcomes

- Implemented JDBC for database connectivity
- Applied OOP principles for modular design
- Handled exceptions and invalid inputs
- Built a real-world backend system with persistent storage

---

## 👨‍💻 Author

Partha Pattanayak
