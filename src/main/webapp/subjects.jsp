<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Subjects - Smart Timetable Generator</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="layout">
    <jsp:include page="/WEB-INF/includes/sidebar.jsp"><jsp:param name="page" value="subjects"/></jsp:include>
    <main class="main-content">
        <div class="page-header">
            <h1>&#128214; Subject Management</h1>
        </div>

        <c:if test="${not empty success}"><div class="alert alert-success">&#9989; ${success}</div></c:if>
        <c:if test="${not empty error}"><div class="alert alert-error">&#9888; ${error}</div></c:if>

        <!-- Add/Edit Form -->
        <div class="card form-card" style="margin-bottom:24px;">
            <div class="card-header">
                <h2>${not empty editSubject ? '&#9999; Edit Subject' : '&#10133; Add New Subject'}</h2>
                <c:if test="${not empty editSubject}">
                    <button class="btn btn-sm btn-outline" onclick="cancelEdit()">Cancel Edit</button>
                </c:if>
            </div>
            <div class="card-body">
                <form action="${pageContext.request.contextPath}/subjects" method="post" onsubmit="return validateSubjectForm()">
                    <c:if test="${not empty editSubject}">
                        <input type="hidden" name="action" value="update">
                        <input type="hidden" name="id" value="${editSubject.id}">
                    </c:if>
                    <div class="form-row">
                        <div class="form-group">
                            <label for="subjectName">Subject Name</label>
                            <input type="text" id="subjectName" name="subjectName"
                                   value="${not empty editSubject ? editSubject.subjectName : ''}"
                                   placeholder="e.g., Mathematics">
                        </div>
                        <div class="form-group">
                            <label for="weeklyHours">Weekly Hours</label>
                            <input type="number" id="weeklyHours" name="weeklyHours" min="1" max="30"
                                   value="${not empty editSubject ? editSubject.weeklyHours : ''}"
                                   placeholder="e.g., 5">
                        </div>
                    </div>
                    <button type="submit" class="btn btn-primary">
                        ${not empty editSubject ? '&#128190; Update Subject' : '&#10133; Add Subject'}
                    </button>
                </form>
            </div>
        </div>

        <!-- Subjects Table -->
        <div class="card">
            <div class="card-header"><h2>All Subjects</h2></div>
            <div class="table-responsive">
                <table class="data-table">
                    <thead>
                        <tr><th>#</th><th>Subject Name</th><th>Weekly Hours</th><th>Actions</th></tr>
                    </thead>
                    <tbody>
                        <c:forEach var="s" items="${subjects}" varStatus="loop">
                            <tr>
                                <td>${loop.index + 1}</td>
                                <td><strong>${s.subjectName}</strong></td>
                                <td>${s.weeklyHours} hrs/week</td>
                                <td class="actions">
                                    <a href="${pageContext.request.contextPath}/subjects?action=edit&id=${s.id}" class="btn btn-sm btn-warning">&#9999; Edit</a>
                                    <a href="${pageContext.request.contextPath}/subjects?action=delete&id=${s.id}" class="btn btn-sm btn-danger">&#128465; Delete</a>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty subjects}">
                            <tr><td colspan="4" style="text-align:center;color:#94a3b8;padding:30px;">No subjects found. Add one above.</td></tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </div>
    </main>
</div>
<script src="${pageContext.request.contextPath}/js/app.js"></script>
</body>
</html>
