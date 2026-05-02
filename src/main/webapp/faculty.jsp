<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Faculty - Smart Timetable Generator</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="layout">
    <jsp:include page="/WEB-INF/includes/sidebar.jsp"><jsp:param name="page" value="faculty"/></jsp:include>
    <main class="main-content">
        <div class="page-header"><h1>&#128104;&#8205;&#127891; Faculty Management</h1></div>

        <c:if test="${not empty success}"><div class="alert alert-success">&#9989; ${success}</div></c:if>
        <c:if test="${not empty error}"><div class="alert alert-error">&#9888; ${error}</div></c:if>

        <div class="card form-card" style="margin-bottom:24px;">
            <div class="card-header">
                <h2>${not empty editFaculty ? '&#9999; Edit Faculty' : '&#10133; Add New Faculty'}</h2>
                <c:if test="${not empty editFaculty}">
                    <button class="btn btn-sm btn-outline" onclick="cancelEdit()">Cancel Edit</button>
                </c:if>
            </div>
            <div class="card-body">
                <form action="${pageContext.request.contextPath}/faculty" method="post" onsubmit="return validateFacultyForm()">
                    <c:if test="${not empty editFaculty}">
                        <input type="hidden" name="action" value="update">
                        <input type="hidden" name="id" value="${editFaculty.id}">
                    </c:if>
                    <div class="form-row">
                        <div class="form-group">
                            <label for="facultyName">Faculty Name</label>
                            <input type="text" id="facultyName" name="facultyName"
                                   value="${not empty editFaculty ? editFaculty.facultyName : ''}"
                                   placeholder="e.g., Dr. Sharma">
                        </div>
                        <div class="form-group">
                            <label for="subjectId">Assigned Subject</label>
                            <select id="subjectId" name="subjectId">
                                <option value="">-- Select Subject --</option>
                                <c:forEach var="s" items="${subjects}">
                                    <option value="${s.id}" ${not empty editFaculty && editFaculty.subjectId == s.id ? 'selected' : ''}>${s.subjectName}</option>
                                </c:forEach>
                            </select>
                        </div>
                    </div>
                    <button type="submit" class="btn btn-primary">
                        ${not empty editFaculty ? '&#128190; Update Faculty' : '&#10133; Add Faculty'}
                    </button>
                </form>
            </div>
        </div>

        <div class="card">
            <div class="card-header"><h2>All Faculty</h2></div>
            <div class="table-responsive">
                <table class="data-table">
                    <thead><tr><th>#</th><th>Faculty Name</th><th>Assigned Subject</th><th>Actions</th></tr></thead>
                    <tbody>
                        <c:forEach var="f" items="${facultyList}" varStatus="loop">
                            <tr>
                                <td>${loop.index + 1}</td>
                                <td><strong>${f.facultyName}</strong></td>
                                <td>${not empty f.subjectName ? f.subjectName : 'Unassigned'}</td>
                                <td class="actions">
                                    <a href="${pageContext.request.contextPath}/faculty?action=edit&id=${f.id}" class="btn btn-sm btn-warning">&#9999; Edit</a>
                                    <a href="${pageContext.request.contextPath}/faculty?action=delete&id=${f.id}" class="btn btn-sm btn-danger">&#128465; Delete</a>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty facultyList}">
                            <tr><td colspan="4" style="text-align:center;color:#94a3b8;padding:30px;">No faculty found.</td></tr>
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
