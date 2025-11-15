<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ page import="java.util.*, com.ems.model.Employee" %>

<!DOCTYPE html>
<html>
<head>
<title>Sort Employees</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>

<h1>Sort Employees</h1>

<div class="form-container">

    <div class="error">${error}</div>

    <form action="sort" method="post">

        <select name="field" required>
            <option value="">-- Select Field --</option>
            <option value="empname">Name</option>
            <option value="age">Age</option>
            <option value="salary">Salary</option>
        </select>

        <select name="order" required>
            <option value="">-- Select Order --</option>
            <option value="asc">Ascending</option>
            <option value="desc">Descending</option>
        </select>

        <button type="submit">Sort Now</button>
    </form>

</div>

<%
    List<Employee> sorted = (List<Employee>) request.getAttribute("sortedList");

    if (sorted != null) {
%>

<table>
    <tr>
        <th>ID</th><th>Name</th><th>Age</th><th>Salary</th>
    </tr>

<% for (Employee e : sorted) { %>
<tr>
    <td><%= e.getEmpid() %></td>
    <td><%= e.getEmpname() %></td>
    <td><%= e.getAge() %></td>
    <td><%= e.getSalary() %></td>
</tr>
<% } %>

</table>

<% } %>

<br>
<a href="employee.jsp">Back</a>

</body>
</html>
