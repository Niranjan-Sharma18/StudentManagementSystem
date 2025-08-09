# Student Management System

A simple Java console application that performs CRUD operations on a MySQL database of students.

## Features
- Add, update, delete, and list students
- Uses JDBC for database connectivity
- Console-based menu-driven UI

## Requirements
- Java 21+
- MySQL database with `student_db` schema and `students` table
- MySQL Connector/J library

## students table
- CREATE TABLE students (     id INT AUTO_INCREMENT PRIMARY KEY,     name VARCHAR(100),     age INT,     email VARCHAR(100) )

## How to run
1. Update your database credentials in the `DatabaseConnection` class.
2. Build and run the project in IntelliJ or your preferred IDE.
3. Use the menu to manage student records.

## Notes
Make sure MySQL is running locally and your database is set up before running the app.
