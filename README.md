# 💰 Expense Tracker System

A Java-based Expense Tracker System with MySQL integration that helps users manage daily expenses and income efficiently.

## 🚀 Features
- User Registration and Login  
- Add, View, Update, Delete Expenses  
- Add and Manage Income  
- Monthly Financial Summary  
- Category-wise Expense Tracking  
- Pie Chart Visualization using JFreeChart  

## 🛠️ Tech Stack
- Java  
- MySQL  
- JDBC  
- JFreeChart  

## 📂 Project Structure
ExpenseTrackerSystem/  
 ├── src/  
 │   ├── Main.java  
 │   ├── ExpenseDAO.java  
 │   ├── UserDAO.java  
 │   ├── DBConnection.java  
 │   ├── ChartGenerator.java  
 ├── lib/  
 │   ├── mysql-connector-j.jar  
 │   ├── jfreechart.jar  

## ⚙️ How to Run
1. Install MySQL and create database:  
   `CREATE DATABASE expense_db;`

2. Update database credentials in `DBConnection.java`

3. Compile the project:  
   `javac -cp ".;../lib/*" *.java`

4. Run the project:  
   `java -cp ".;../lib/*" Main`

## 📊 Output
- Console-based expense management  
- Expense summary with remaining balance  
- Pie chart visualization  

## 👤 Author
Vanshi Chaudhary
