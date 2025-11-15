<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Employees | EMS</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="container">
    <h1>Manage Employees</h1>
    <h2>Quick Actions</h2>

    <!-- Add Employee -->
    <form action="add" method="get">
        <button type="submit">Add Employee</button>
    </form>
    <br>

    <!-- View Employees -->
    <form action="view" method="get">
        <button type="submit">View Employees</button>
    </form>
    <br>

    <!-- Update Employee -->
    <form action="update" method="get">
        <button type="submit">Update Employee</button>
    </form>
    <br>

    <!-- Delete Employee -->
    <form action="delete" method="get">
        <button type="submit">Delete Employee</button>
    </form>
    <br>

    <!-- Dashboard -->
    <form action="dashboard" method="get">
        <button type="submit">Dashboard</button>
    </form>
    <br>

    <!-- Sort Employees -->
    <form action="sortemployee.jsp" method="get">
        <button type="submit">Sort Employees</button>
    </form>
    <br>

    <a href="employee.jsp">Back to Home</a> &nbsp; | &nbsp;
    <a href="login.html">Logout</a>
</div>

</body>
</html>
