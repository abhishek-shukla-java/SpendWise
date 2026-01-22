SpendWise-Daily Expense Tracker
====================

Project Description:
--------------------
The Daily Expense Tracker is a Java-based application developed using
Core Java, JDBC, and MySQL. The project allows users to manage their
daily expenses by adding, viewing, deleting expenses, and calculating
the total expense.

The application provides two interfaces:
1. Console-based application
2. GUI-based application using Swing

This project is developed as a Java Mini Project for college submission.


Technologies Used:
------------------
- Java (Core Java)
- JDBC (Java Database Connectivity)
- MySQL
- Swing (GUI)
- Command Line Interface


Project Structure:
------------------
DailyExpenseTracker
|
|-- src
|   |-- db
|   |   |-- Db.java
|   |
|   |-- dbtest
|   |   |-- DbTest.java        (Console Application - Main Class)
|   |
|   |-- model
|   |   |-- Expense.java
|   |
|   |-- dao
|   |   |-- ExpenseDAO.java
|   |
|   |-- ui
|       |-- MainApp.java       (GUI Entry Point)
|       |-- ExpenseSwingUI.java
|
|-- lib
|   |-- mysql-connector-j.jar
|
|-- README.txt


Database Details:
-----------------
Database Name : expense_tracker  
Table Name    : expenses

Table Structure:
----------------
CREATE TABLE expenses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100),
    amount DOUBLE,
    category VARCHAR(50),
    expense_date DATE
);


Features:
---------
Console Version:
- Add expense
- View all expenses
- Delete expense by ID
- View total expense
- Menu-driven program using loop

GUI Version (Swing):
- Add expense
- View all expenses
- User-friendly graphical interface
- GUI launched using MainApp.java

Database Handling:
- Automatic database connection using JDBC
- Uses PreparedStatement for secure SQL execution


How to Run the Project:
----------------------

1. Start MySQL Server
2. Ensure database credentials are correct in Db.java
3. Open terminal inside src folder

Compile:
--------
javac db/*.java dao/*.java model/*.java ui/*.java dbtest/*.java

Run Console Application:
------------------------
java dbtest.DbTest

Run GUI Application:
--------------------
java ui.MainApp


Sample Output (Console):
-----------------------
1. Add Expense
2. View Expenses
3. Delete Expense
4. View Total Expense
0. Exit


Learning Outcomes:
------------------
- Understanding JDBC and MySQL integration
- Using PreparedStatement and ResultSet
- Implementing CRUD operations
- Console and GUI-based Java applications
- Basic project architecture (model, dao, ui)


Future Enhancements:
--------------------
- Update expense records
- Monthly or yearly expense reports
- JTable-based GUI view
- User login system
- Export expenses to file


👨‍💻 Author

Abhishek Shukla
Java Developer | Full Stack Learner


📄 License

This project is developed for learning and educational purposes.