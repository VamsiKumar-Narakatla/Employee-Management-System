<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<title>Edit Employee</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="form-container">

    <h1>Edit Employee</h1>

    <c:choose>

        <c:when test="${not empty emp}">
            <form action="updatingform" method="post">

                <input type="number" name="empid" value="${emp.empid}" readonly>
                <input type="text" name="empname" value="${emp.empname}" required>
                <input type="number" name="age" value="${emp.age}" required>
                <input type="number" name="salary" value="${emp.salary}" required>

                <button type="submit">Update Now</button>

            </form>
        </c:when>

        <c:otherwise>
            <p class="error">Employee not found!</p>
        </c:otherwise>

    </c:choose>

    <a href="employee.jsp">Back</a>

</div>

</body>
</html>
