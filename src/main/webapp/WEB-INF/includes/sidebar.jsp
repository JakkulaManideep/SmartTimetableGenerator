<%-- Sidebar Navigation Include --%>
<%@ page contentType="text/html;charset=UTF-8" %>
<aside class="sidebar">
    <div class="sidebar-header">
        <h2>&#128218; Smart Timetable</h2>
        <p>Admin Panel</p>
    </div>
    <nav class="sidebar-nav">
        <a href="${pageContext.request.contextPath}/dashboard" class="${param.page == 'dashboard' ? 'active' : ''}">
            <span class="nav-icon">&#127968;</span> Dashboard
        </a>
        <a href="${pageContext.request.contextPath}/subjects" class="${param.page == 'subjects' ? 'active' : ''}">
            <span class="nav-icon">&#128214;</span> Subjects
        </a>
        <a href="${pageContext.request.contextPath}/faculty" class="${param.page == 'faculty' ? 'active' : ''}">
            <span class="nav-icon">&#128104;&#8205;&#127891;</span> Faculty
        </a>
        <a href="${pageContext.request.contextPath}/rooms" class="${param.page == 'rooms' ? 'active' : ''}">
            <span class="nav-icon">&#127970;</span> Rooms
        </a>
        <a href="${pageContext.request.contextPath}/slots" class="${param.page == 'slots' ? 'active' : ''}">
            <span class="nav-icon">&#128339;</span> Time Slots
        </a>
        <a href="${pageContext.request.contextPath}/timetable" class="${param.page == 'timetable' ? 'active' : ''}">
            <span class="nav-icon">&#128197;</span> Timetable
        </a>
    </nav>
    <div class="sidebar-footer">
        <a href="${pageContext.request.contextPath}/logout" class="btn btn-outline" style="width:100%;justify-content:center;border-color:rgba(255,255,255,0.3);color:rgba(255,255,255,0.8);">
            &#128682; Logout
        </a>
    </div>
</aside>
