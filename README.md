# Employee Management System (EMS)

A clean and fully working Employee Management System built using Java, JSP, Servlets, JDBC, MySQL and Tomcat, following the MVC architecture. Includes login, dashboard, sorting, validations, and a clean UI.

## 🚀 Tech Stack
- Java (JDK 17)
- JSP & Servlets
- JDBC
- MySQL
- Maven (WAR packaging)
- Apache Tomcat 9
- VS Code

## 📌 Features
- Add Employee
- View Employees
- Update Employee
- Delete Employee
- Login Authentication
- Sorting (Name / Age / Salary)
- Dashboard with statistics (Total, Min, Max, Avg Salary)
- Input Validation (Backend)
- Modern UI (Shared style.css)
- Clean folder structure

## 🗂 Project Structure
src/main/java/com/ems/
 ├── controller/
 ├── dao/
 ├── model/
 └── service/

src/main/webapp/
 ├── css/style.css
 ├── login.html
 ├── employee.jsp
 ├── addemployee.jsp
 ├── viewemployee.jsp
 ├── update.jsp
 ├── updateemployee.jsp
 ├── delete.jsp
 ├── sortemployee.jsp
 ├── dashboard.jsp
 ├── success.jsp
 └── WEB-INF/web.xml

## 💾 Database Setup

CREATE DATABASE emsdb;
USE emsdb;

CREATE TABLE empms (
    empid INT PRIMARY KEY AUTO_INCREMENT,
    empname VARCHAR(100),
    age INT,
    salary DOUBLE
);

CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50),
    password VARCHAR(50)
);

INSERT INTO users(username, password)
VALUES ('admin', 'admin123');

## ▶️ How to Run

1. Build project using Maven:
mvn clean install

2. Copy generated WAR file:
target/EmployeeManagementSystem.war

Paste into:
tomcat/webapps/

3. Start Tomcat and open:
http://localhost:8080/EmployeeManagementSystem/

Login:
username: admin
password: admin123

## 👨‍💻 Developer
Vamsi Kumar Narakatla  
Email: vamsikumarnarakatla@gmail.com  
LinkedIn: linkedin.com/in/vamsikumar-narakatla
