<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Task</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>

<nav class="navbar navbar-dark bg-dark px-4">
    <span class="navbar-brand">Add New Task</span>
    <a href="home" class="btn btn-light btn-sm">Back</a>
</nav>

<div class="container mt-4">

    <div class="col-md-6 mx-auto card p-4 shadow">

		<form action="/tasks/add" method="post">


            <div class="mb-3">
                <label class="form-label">Task Title</label>
                <input type="text" name="title" class="form-control" required />
            </div>

            <div class="mb-3">
                <label class="form-label">Description</label>
                <textarea name="description" class="form-control" rows="3" required></textarea>
            </div>

            <div class="mb-3">
                <label class="form-label">Deadline</label>
				<input type="date" name="dueDate" class="form-control" required />
            </div>

            <div class="mb-3">
                <label class="form-label">Status</label>
				<select name="status" class="form-select">
				    <option value="PENDING">Pending</option>
				    <option value="IN_PROGRESS">In Progress</option>
				    <option value="DONE">Completed</option>
				</select>

            </div>

            <button class="btn btn-primary w-100">Save Task</button>
        </form>

    </div>

</div>

</body>
</html>
