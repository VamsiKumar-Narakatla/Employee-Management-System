<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.ems.model.Employee" %>

<!DOCTYPE html>
<html>
<head>
<title>View Employees</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>

<h1>Employee List</h1>

<%
    List<Employee> list = (List<Employee>) request.getAttribute("emplist");
%>

<table>
    <tr>
        <th>ID</th><th>Name</th><th>Age</th><th>Salary</th>
    </tr>

<% if (list != null) {
       for (Employee e : list) { %>

<tr>
    <td><%= e.getEmpid() %></td>
    <td><%= e.getEmpname() %></td>
    <td><%= e.getAge() %></td>
    <td><%= e.getSalary() %></td>
</tr>

<% } } %>

</table>

<a href="employee.jsp">Back</a>

</body>
</html>
