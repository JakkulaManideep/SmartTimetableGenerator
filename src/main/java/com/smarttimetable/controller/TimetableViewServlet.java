package com.smarttimetable.controller;

import com.smarttimetable.dao.FacultyDAO;
import com.smarttimetable.dao.TimeSlotDAO;
import com.smarttimetable.dao.TimetableDAO;
import com.smarttimetable.model.Faculty;
import com.smarttimetable.model.TimeSlot;
import com.smarttimetable.model.TimetableEntry;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

/**
 * Servlet for viewing the generated timetable.
 * Supports full timetable view and faculty-wise filtering.
 */
public class TimetableViewServlet extends HttpServlet {

    private TimetableDAO timetableDAO;
    private TimeSlotDAO timeSlotDAO;
    private FacultyDAO facultyDAO;

    @Override
    public void init() throws ServletException {
        timetableDAO = new TimetableDAO();
        timeSlotDAO = new TimeSlotDAO();
        facultyDAO = new FacultyDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Check for generation message in session
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("ttMessage") != null) {
            String msg = (String) session.getAttribute("ttMessage");
            session.removeAttribute("ttMessage");
            if (msg.startsWith("success:")) {
                request.setAttribute("success", msg.substring(8));
            } else if (msg.startsWith("error:")) {
                request.setAttribute("error", msg.substring(6));
            }
        }

        // Check for faculty filter
        String facultyIdStr = request.getParameter("facultyId");
        List<TimetableEntry> entries;

        if (facultyIdStr != null && !facultyIdStr.trim().isEmpty() && !"all".equals(facultyIdStr)) {
            try {
                int facultyId = Integer.parseInt(facultyIdStr);
                entries = timetableDAO.getByFacultyId(facultyId);
                request.setAttribute("selectedFacultyId", facultyId);
            } catch (NumberFormatException e) {
                entries = timetableDAO.getAll();
            }
        } else {
            entries = timetableDAO.getAll();
        }

        // Check for search query
        String searchQuery = request.getParameter("search");
        if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            String query = searchQuery.trim().toLowerCase();
            entries.removeIf(entry ->
                !entry.getSubjectName().toLowerCase().contains(query) &&
                !entry.getFacultyName().toLowerCase().contains(query) &&
                !entry.getRoomName().toLowerCase().contains(query) &&
                !entry.getDayName().toLowerCase().contains(query)
            );
            request.setAttribute("searchQuery", searchQuery);
        }

        // Load time slots and faculty for the view
        List<TimeSlot> slots = timeSlotDAO.getAll();
        List<Faculty> facultyList = facultyDAO.getAll();

        request.setAttribute("entries", entries);
        request.setAttribute("slots", slots);
        request.setAttribute("facultyList", facultyList);
        request.getRequestDispatcher("/timetable.jsp").forward(request, response);
    }
}
