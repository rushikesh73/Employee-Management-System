<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Employee Management</title>

<!-- Bootstrap CSS only -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    body {
        background: linear-gradient(135deg, #fdfbfb, #ebedee);
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    }
    .container {
        margin-top: 80px;
        max-width: 500px;
    }
    .card {
        border-radius: 16px;
        box-shadow: 0 8px 20px rgba(0,0,0,0.15);
        padding: 40px;
    }
    .card h2 {
        font-weight: bold;
        color: #2c3e50;
        margin-bottom: 30px;
    }
    .btn-custom {
        width: 100%;
        padding: 14px;
        font-size: 18px;
        border-radius: 12px;
        margin-bottom: 16px;
        font-weight: 600;
        transition: 0.3s;
    }
    .btn-custom:hover {
        transform: scale(1.05);
        box-shadow: 0px 6px 12px rgba(0,0,0,0.2);
    }
</style>
</head>
<body>

<div class="container">
    <div class="card text-center">
        <h2>Employee Management</h2>

        <form action="/addEmployee">
            <button type="submit" class="btn btn-success btn-custom">Add New Employee</button>
        </form>

        <form action="/viewEmployee">
            <button type="submit" class="btn btn-info btn-custom">View Employee by ID</button>
        </form>

        <form action="/updateEmployee">
            <button type="submit" class="btn btn-warning btn-custom">Update Employee</button>
        </form>

        <form action="deleteEmployee">
            <button type="submit" class="btn btn-danger btn-custom">Delete Employee</button>
        </form>

        <form action="/viewAllEmployees">
            <button type="submit" class="btn btn-primary btn-custom">View All Employees</button>
        </form>
    </div>
</div>

</body>
</html>
