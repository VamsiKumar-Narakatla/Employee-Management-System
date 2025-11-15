<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<title>Add Employee</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="form-container">
    <h1>Add Employee</h1>

    <c:if test="${not empty error}">
        <p class="error">${error}</p>
    </c:if>

    <form action="adding" method="post">
        <input type="text" name="ename" placeholder="Name" required>
        <input type="number" name="age" placeholder="Age" required>
        <input type="number" name="sal" placeholder="Salary" required>
        <button type="submit">Add</button>
    </form>

    <a href="employee.jsp">Back</a>
</div>

</body>
</html>
