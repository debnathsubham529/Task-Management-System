<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Your Tasks</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>

<nav class="navbar navbar-dark bg-dark px-4">
    <span class="navbar-brand">Your Tasks</span>
    <a href="home" class="btn btn-light btn-sm">Back</a>
</nav>

<div class="container mt-4">

    <table class="table table-striped table-bordered shadow">
        <thead class="table-dark">
        <tr>
            <th>Task ID</th>
            <th>Title</th>
            <th>Description</th>
            <th>Deadline</th>
            <th>Status</th>
            <th>Actions</th>
        </tr>
        </thead>

        <tbody>
        <c:forEach var="task" items="${tasks}">
            <tr>
                <td>${task.id}</td>
                <td>${task.title}</td>
                <td>${task.description}</td>
                <td>${task.dueDate}</td>
                <td>
                    <form action="/tasks/status/${task.id}" method="get">
                        <select name="status" class="form-select" onchange="this.form.submit()">
                            <option value="PENDING" ${task.status == 'PENDING' ? 'selected' : ''}>Pending</option>
                            <option value="IN_PROGRESS" ${task.status == 'IN_PROGRESS' ? 'selected' : ''}>In Progress</option>
                            <option value="DONE" ${task.status == 'DONE' ? 'selected' : ''}>Completed</option>
                        </select>
                    </form>
                </td>
                <td>
                    <a href="/tasks/delete/${task.id}" class="btn btn-danger btn-sm"
                       onclick="return confirm('Are you sure you want to delete this task?')">Delete</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

</div>

</body>
</html>
