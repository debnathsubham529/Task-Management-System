<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Home - Task Dashboard</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>

<nav class="navbar navbar-dark bg-dark px-4">
    <span class="navbar-brand">Task Management</span>
    <a href="logout" class="btn btn-danger btn-sm">Logout</a>
</nav>

<div class="container mt-4">
    <h3>Welcome, ${user.username}</h3>
    <p class="text-secondary">Manage all your tasks in one place.</p>

    <div class="mt-4">
		<a href="/tasks/add" class="btn btn-primary">Add Task</a>
        <a href="/tasks" class="btn btn-outline-secondary">View All Tasks</a>
    </div>
</div>

</body>
</html>
