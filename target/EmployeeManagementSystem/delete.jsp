<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<title>Delete Employee</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="form-container">

    <h1>Delete Employee</h1>

    <c:if test="${not empty error}">
        <p class="error">${error}</p>
    </c:if>

    <form action="deleteid" method="post">
        <input type="number" name="empid" placeholder="Enter Employee ID" required>
        <button type="submit">Delete</button>
    </form>

    <a href="employee.jsp">Back</a>

</div>

</body>
</html>
