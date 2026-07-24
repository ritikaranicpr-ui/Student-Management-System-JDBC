# Student Management System (Java + JDBC + MySQL)

## 📌 Project Description

The **Student Management System** is a console-based Java application that manages student records using **JDBC (Java Database Connectivity)** and **MySQL**. It allows users to perform CRUD (Create, Read, Update, Delete) operations through a menu-driven interface. The project demonstrates how Java applications connect to a relational database and execute SQL queries.

## 🚀 Features

* Add a new student
* View all student records
* Search a student by ID
* Update student details
* Delete a student record
* Menu-driven console interface
* MySQL database connectivity using JDBC
* Uses `PreparedStatement` for secure SQL execution

## 🛠️ Technologies Used

* Java
* JDBC (Java Database Connectivity)
* MySQL
* MySQL Workbench
* IntelliJ IDEA

## 📂 Project Structure

```text
StudentManagementSystemJDBC
│
├── src
│   ├── DBConnection.java
│   ├── Student.java
│   ├── StudentDAO.java
│   └── Main.java
│
└── mysql-connector-j.jar
```

## 🗄️ Database Details

**Database Name:** `studentdb`

**Table Name:** `students`

| Column | Data Type   | Description   |
| ------ | ----------- | ------------- |
| id     | INT         | Primary Key   |
| name   | VARCHAR(50) | Student Name  |
| course | VARCHAR(50) | Course Name   |
| marks  | DOUBLE      | Student Marks |

## ⚙️ How to Run the Project

1. Install Java JDK.
2. Install MySQL Server and MySQL Workbench.
3. Create the `studentdb` database.
4. Create the `students` table.
5. Download the MySQL Connector/J JAR file.
6. Add the JAR file to IntelliJ IDEA (Project Structure → Libraries).
7. Update the database username and password in `DBConnection.java`.
8. Run `Main.java`.
9. Use the console menu to perform CRUD operations.

## 💻 Sample Output

```text
===== Student Management System =====

1. Add Student
2. View Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit

Enter Choice:
```

## 📚 JDBC Concepts Used

* DriverManager
* Connection
* Statement
* PreparedStatement
* ResultSet
* SQL Queries
* CRUD Operations

## 🎯 Learning Outcomes

* Connect Java applications with MySQL using JDBC.
* Perform CRUD operations on a database.
* Execute SQL queries from Java.
* Understand database-driven application development.
* Gain practical experience with backend programming concepts.

## 🔮 Future Enhancements

* User Login Authentication
* Course Management
* Student Attendance Module
* Marks Report Generation
* Java Swing/JavaFX GUI
* Export Data to Excel or PDF

## 👩‍💻 Author

**Ritika Rani**

Java Developer Intern

---

**If you found this project useful, don't forget to ⭐ this repository!**
