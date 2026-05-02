<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Timetable - Smart Timetable Generator</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="layout">
    <jsp:include page="/WEB-INF/includes/sidebar.jsp"><jsp:param name="page" value="timetable"/></jsp:include>
    <main class="main-content">
        <div class="page-header">
            <h1>&#128197; Weekly Timetable</h1>
            <div style="display:flex;gap:10px;flex-wrap:wrap;">
                <form action="${pageContext.request.contextPath}/generate-timetable" method="post" style="display:inline;">
                    <button type="submit" class="btn btn-success">&#9889; Generate Timetable</button>
                </form>
                <c:set var="exportUrl" value="${pageContext.request.contextPath}/export-pdf"/>
                <c:if test="${not empty selectedFacultyId}"><c:set var="exportUrl" value="${exportUrl}?facultyId=${selectedFacultyId}"/></c:if>
                <a href="${exportUrl}" class="btn btn-info">&#128196; Export PDF</a>
            </div>
        </div>

        <c:if test="${not empty success}"><div class="alert alert-success">&#9989; ${success}</div></c:if>
        <c:if test="${not empty error}"><div class="alert alert-error">&#9888; ${error}</div></c:if>

        <!-- Controls: Faculty Filter + Search -->
        <div class="timetable-controls">
            <form action="${pageContext.request.contextPath}/timetable" method="get" style="display:flex;gap:10px;flex-wrap:wrap;align-items:center;">
                <select name="facultyId" onchange="this.form.submit()">
                    <option value="all">All Faculty</option>
                    <c:forEach var="f" items="${facultyList}">
                        <option value="${f.id}" ${selectedFacultyId == f.id ? 'selected' : ''}>${f.facultyName}</option>
                    </c:forEach>
                </select>
                <input type="text" id="searchInput" placeholder="&#128269; Search timetable..." oninput="searchTimetable()" value="${searchQuery}">
            </form>
        </div>

        <!-- Timetable Grid -->
        <div class="card">
            <div class="table-responsive">
                <c:choose>
                    <c:when test="${not empty entries}">
                        <table class="timetable-grid">
                            <thead>
                                <tr>
                                    <th>Time Slot</th>
                                    <th>Monday</th>
                                    <th>Tuesday</th>
                                    <th>Wednesday</th>
                                    <th>Thursday</th>
                                    <th>Friday</th>
                                    <th>Saturday</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="slot" items="${slots}">
                                    <tr>
                                        <td class="slot-cell">${slot.startTime} - ${slot.endTime}</td>
                                        <c:forTokens var="day" items="Monday,Tuesday,Wednesday,Thursday,Friday,Saturday" delims=",">
                                            <c:set var="found" value="false"/>
                                            <c:forEach var="entry" items="${entries}">
                                                <c:if test="${entry.dayName == day and entry.slotId == slot.id and not found}">
                                                    <td class="tt-color-${entry.subjectId mod 8}">
                                                        <span class="tt-subject">${entry.subjectName}</span>
                                                        <span class="tt-faculty">${entry.facultyName}</span>
                                                        <span class="tt-room">${entry.roomName}</span>
                                                    </td>
                                                    <c:set var="found" value="true"/>
                                                </c:if>
                                            </c:forEach>
                                            <c:if test="${not found}">
                                                <td class="empty-cell">-</td>
                                            </c:if>
                                        </c:forTokens>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </c:when>
                    <c:otherwise>
                        <div style="text-align:center;padding:60px 20px;color:#94a3b8;">
                            <div style="font-size:4rem;margin-bottom:16px;">&#128197;</div>
                            <h2 style="color:#64748b;margin-bottom:8px;">No Timetable Generated Yet</h2>
                            <p>Click the "Generate Timetable" button to create a clash-free weekly schedule.</p>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </main>
</div>
<script src="${pageContext.request.contextPath}/js/app.js"></script>
</body>
</html>
