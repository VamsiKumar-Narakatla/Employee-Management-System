<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
<title>Dashboard</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>

<h1>Employee Dashboard</h1>

<div class="card-container">

    <div class="card">
        <h3>Total Employees</h3>
        <p>${total}</p>
    </div>

    <div class="card">
        <h3>Highest Salary</h3>
        <p>${max}</p>
    </div>

    <div class="card">
        <h3>Lowest Salary</h3>
        <p>${min}</p>
    </div>

    <div class="card">
        <h3>Average Salary</h3>
        <p>${avg}</p>
    </div>

</div>

<a href="employee.jsp">Back</a>

</body>
</html>
