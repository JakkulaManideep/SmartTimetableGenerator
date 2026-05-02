<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Time Slots - Smart Timetable Generator</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="layout">
    <jsp:include page="/WEB-INF/includes/sidebar.jsp"><jsp:param name="page" value="slots"/></jsp:include>
    <main class="main-content">
        <div class="page-header"><h1>&#128339; Time Slot Management</h1></div>

        <c:if test="${not empty success}"><div class="alert alert-success">&#9989; ${success}</div></c:if>
        <c:if test="${not empty error}"><div class="alert alert-error">&#9888; ${error}</div></c:if>

        <div class="card form-card" style="margin-bottom:24px;">
            <div class="card-header">
                <h2>${not empty editSlot ? '&#9999; Edit Time Slot' : '&#10133; Add New Time Slot'}</h2>
                <c:if test="${not empty editSlot}">
                    <button class="btn btn-sm btn-outline" onclick="cancelEdit()">Cancel Edit</button>
                </c:if>
            </div>
            <div class="card-body">
                <form action="${pageContext.request.contextPath}/slots" method="post" onsubmit="return validateSlotForm()">
                    <c:if test="${not empty editSlot}">
                        <input type="hidden" name="action" value="update">
                        <input type="hidden" name="id" value="${editSlot.id}">
                    </c:if>
                    <div class="form-row">
                        <div class="form-group">
                            <label for="startTime">Start Time</label>
                            <input type="time" id="startTime" name="startTime"
                                   value="${not empty editSlot ? editSlot.startTime : ''}">
                        </div>
                        <div class="form-group">
                            <label for="endTime">End Time</label>
                            <input type="time" id="endTime" name="endTime"
                                   value="${not empty editSlot ? editSlot.endTime : ''}">
                        </div>
                    </div>
                    <button type="submit" class="btn btn-primary">
                        ${not empty editSlot ? '&#128190; Update Slot' : '&#10133; Add Slot'}
                    </button>
                </form>
            </div>
        </div>

        <div class="card">
            <div class="card-header"><h2>All Time Slots</h2></div>
            <div class="table-responsive">
                <table class="data-table">
                    <thead><tr><th>#</th><th>Start Time</th><th>End Time</th><th>Display</th><th>Actions</th></tr></thead>
                    <tbody>
                        <c:forEach var="ts" items="${slots}" varStatus="loop">
                            <tr>
                                <td>${loop.index + 1}</td>
                                <td>${ts.startTime}</td>
                                <td>${ts.endTime}</td>
                                <td><strong>${ts.startTime} - ${ts.endTime}</strong></td>
                                <td class="actions">
                                    <a href="${pageContext.request.contextPath}/slots?action=edit&id=${ts.id}" class="btn btn-sm btn-warning">&#9999; Edit</a>
                                    <a href="${pageContext.request.contextPath}/slots?action=delete&id=${ts.id}" class="btn btn-sm btn-danger">&#128465; Delete</a>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty slots}">
                            <tr><td colspan="5" style="text-align:center;color:#94a3b8;padding:30px;">No time slots found.</td></tr>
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
