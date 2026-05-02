<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - Smart Timetable Generator</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="layout">
    <jsp:include page="/WEB-INF/includes/sidebar.jsp"><jsp:param name="page" value="dashboard"/></jsp:include>

    <main class="main-content">
        <div class="page-header">
            <div>
                <h1>&#127968; Dashboard</h1>
                <span class="breadcrumb">Welcome, ${sessionScope.adminUsername}!</span>
            </div>
        </div>

        <!-- Stats Cards -->
        <div class="stats-grid">
            <div class="stat-card">
                <div class="card-icon">&#128214;</div>
                <div class="card-value">${subjectCount}</div>
                <div class="card-label">Total Subjects</div>
            </div>
            <div class="stat-card">
                <div class="card-icon">&#128104;&#8205;&#127891;</div>
                <div class="card-value">${facultyCount}</div>
                <div class="card-label">Total Faculty</div>
            </div>
            <div class="stat-card">
                <div class="card-icon">&#127970;</div>
                <div class="card-value">${roomCount}</div>
                <div class="card-label">Total Rooms</div>
            </div>
            <div class="stat-card">
                <div class="card-icon">&#128339;</div>
                <div class="card-value">${slotCount}</div>
                <div class="card-label">Time Slots</div>
            </div>
            <div class="stat-card">
                <div class="card-icon">&#128197;</div>
                <div class="card-value">${timetableCount}</div>
                <div class="card-label">Timetable Entries</div>
            </div>
        </div>

        <!-- Quick Actions -->
        <div class="page-header"><h1>Quick Actions</h1></div>
        <div class="quick-actions">
            <a href="${pageContext.request.contextPath}/subjects" class="quick-action-card">
                <div class="qa-icon">&#128214;</div>
                <div class="qa-text"><h3>Manage Subjects</h3><p>Add or edit subjects</p></div>
            </a>
            <a href="${pageContext.request.contextPath}/faculty" class="quick-action-card">
                <div class="qa-icon">&#128104;&#8205;&#127891;</div>
                <div class="qa-text"><h3>Manage Faculty</h3><p>Assign faculty to subjects</p></div>
            </a>
            <a href="${pageContext.request.contextPath}/rooms" class="quick-action-card">
                <div class="qa-icon">&#127970;</div>
                <div class="qa-text"><h3>Manage Rooms</h3><p>Add classrooms and labs</p></div>
            </a>
            <a href="${pageContext.request.contextPath}/timetable" class="quick-action-card">
                <div class="qa-icon">&#9889;</div>
                <div class="qa-text"><h3>View Timetable</h3><p>Generate & view schedule</p></div>
            </a>
        </div>
    </main>
</div>
<script src="${pageContext.request.contextPath}/js/app.js"></script>
</body>
</html>
