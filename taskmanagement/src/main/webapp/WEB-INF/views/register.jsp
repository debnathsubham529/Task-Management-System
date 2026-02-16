<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>User Registration</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="col-md-6 mx-auto card p-4 shadow">
        <h3 class="text-center mb-3">Create Account</h3>

        <form action="register" method="post">
            <div class="mb-3">
				<label class="form-label">Username</label>
				<input type="text" name="username" class="form-control" required />

            </div>

            <div class="mb-3">
                <label class="form-label">Email Address</label>
                <input type="email" name="email" class="form-control" required />
            </div>

            <div class="mb-3">
                <label class="form-label">Create Password</label>
                <input type="password" name="password" class="form-control" required />
            </div>

            <button class="btn btn-primary w-100">Register</button>

            <p class="text-center mt-3">
                Already have an account? <a href="login">Login</a>
            </p>
        </form>
    </div>
</div>

</body>
</html>
