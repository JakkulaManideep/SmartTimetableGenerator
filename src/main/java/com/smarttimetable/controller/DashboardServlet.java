package com.smarttimetable.controller;

import com.smarttimetable.dao.*;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet for the admin dashboard.
 * Displays summary statistics (counts of subjects, faculty, rooms, slots, timetable entries).
 */
public class DashboardServlet extends HttpServlet {

    private SubjectDAO subjectDAO;
    private FacultyDAO facultyDAO;
    private RoomDAO roomDAO;
    private TimeSlotDAO timeSlotDAO;
    private TimetableDAO timetableDAO;

    @Override
    public void init() throws ServletException {
        subjectDAO = new SubjectDAO();
        facultyDAO = new FacultyDAO();
        roomDAO = new RoomDAO();
        timeSlotDAO = new TimeSlotDAO();
        timetableDAO = new TimetableDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Fetch counts for dashboard cards
        request.setAttribute("subjectCount", subjectDAO.getCount());
        request.setAttribute("facultyCount", facultyDAO.getCount());
        request.setAttribute("roomCount", roomDAO.getCount());
        request.setAttribute("slotCount", timeSlotDAO.getCount());
        request.setAttribute("timetableCount", timetableDAO.getCount());

        request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
    }
}
