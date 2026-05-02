<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - Smart Timetable Generator</title>
    <meta name="description" content="Admin login for Smart Timetable Generator">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="login-page">
    <div class="login-card">
        <div class="logo">
            <span class="icon">&#128218;</span>
            <h1>Smart Timetable</h1>
            <p>Admin Login</p>
        </div>

        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-error">&#9888; ${error}</div>
        <% } %>
        <% if ("loggedout".equals(request.getParameter("msg"))) { %>
            <div class="alert alert-success">&#9989; You have been logged out successfully.</div>
        <% } %>

        <form action="${pageContext.request.contextPath}/login" method="post" onsubmit="return validateLoginForm()">
            <div class="form-group">
                <label for="username">Username</label>
                <input type="text" id="username" name="username" placeholder="Enter your username"
                       value="${username}" autocomplete="username">
            </div>
            <div class="form-group">
                <label for="password">Password</label>
                <input type="password" id="password" name="password" placeholder="Enter your password"
                       autocomplete="current-password">
            </div>
            <button type="submit" class="btn btn-primary btn-block">&#128274; Sign In</button>
        </form>

        <p style="text-align:center;margin-top:20px;font-size:0.8rem;color:#94a3b8;">
            Default: admin / admin123
        </p>
    </div>
</div>
<script src="${pageContext.request.contextPath}/js/app.js"></script>
</body>
</html>
