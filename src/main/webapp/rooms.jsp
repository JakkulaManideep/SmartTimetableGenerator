<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Rooms - Smart Timetable Generator</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="layout">
    <jsp:include page="/WEB-INF/includes/sidebar.jsp"><jsp:param name="page" value="rooms"/></jsp:include>
    <main class="main-content">
        <div class="page-header"><h1>&#127970; Room Management</h1></div>

        <c:if test="${not empty success}"><div class="alert alert-success">&#9989; ${success}</div></c:if>
        <c:if test="${not empty error}"><div class="alert alert-error">&#9888; ${error}</div></c:if>

        <div class="card form-card" style="margin-bottom:24px;">
            <div class="card-header">
                <h2>${not empty editRoom ? '&#9999; Edit Room' : '&#10133; Add New Room'}</h2>
                <c:if test="${not empty editRoom}">
                    <button class="btn btn-sm btn-outline" onclick="cancelEdit()">Cancel Edit</button>
                </c:if>
            </div>
            <div class="card-body">
                <form action="${pageContext.request.contextPath}/rooms" method="post" onsubmit="return validateRoomForm()">
                    <c:if test="${not empty editRoom}">
                        <input type="hidden" name="action" value="update">
                        <input type="hidden" name="id" value="${editRoom.id}">
                    </c:if>
                    <div class="form-row">
                        <div class="form-group">
                            <label for="roomName">Room Name</label>
                            <input type="text" id="roomName" name="roomName"
                                   value="${not empty editRoom ? editRoom.roomName : ''}"
                                   placeholder="e.g., Room 101">
                        </div>
                        <div class="form-group">
                            <label for="roomType">Room Type</label>
                            <select id="roomType" name="roomType">
                                <option value="">-- Select Type --</option>
                                <option value="Classroom" ${not empty editRoom && editRoom.roomType == 'Classroom' ? 'selected' : ''}>Classroom</option>
                                <option value="Lab" ${not empty editRoom && editRoom.roomType == 'Lab' ? 'selected' : ''}>Lab</option>
                            </select>
                        </div>
                    </div>
                    <button type="submit" class="btn btn-primary">
                        ${not empty editRoom ? '&#128190; Update Room' : '&#10133; Add Room'}
                    </button>
                </form>
            </div>
        </div>

        <div class="card">
            <div class="card-header"><h2>All Rooms</h2></div>
            <div class="table-responsive">
                <table class="data-table">
                    <thead><tr><th>#</th><th>Room Name</th><th>Type</th><th>Actions</th></tr></thead>
                    <tbody>
                        <c:forEach var="r" items="${rooms}" varStatus="loop">
                            <tr>
                                <td>${loop.index + 1}</td>
                                <td><strong>${r.roomName}</strong></td>
                                <td><span class="badge ${r.roomType == 'Lab' ? 'badge-lab' : 'badge-classroom'}">${r.roomType}</span></td>
                                <td class="actions">
                                    <a href="${pageContext.request.contextPath}/rooms?action=edit&id=${r.id}" class="btn btn-sm btn-warning">&#9999; Edit</a>
                                    <a href="${pageContext.request.contextPath}/rooms?action=delete&id=${r.id}" class="btn btn-sm btn-danger">&#128465; Delete</a>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty rooms}">
                            <tr><td colspan="4" style="text-align:center;color:#94a3b8;padding:30px;">No rooms found.</td></tr>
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
