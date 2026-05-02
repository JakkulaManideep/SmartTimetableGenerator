package com.smarttimetable.controller;

import com.smarttimetable.dao.SubjectDAO;
import com.smarttimetable.model.Subject;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet handling Subject CRUD operations.
 * GET: Lists all subjects or loads one for editing.
 * POST: Handles add, update, and delete actions.
 */
public class SubjectServlet extends HttpServlet {

    private SubjectDAO subjectDAO;

    @Override
    public void init() throws ServletException {
        subjectDAO = new SubjectDAO();
    }

    /**
     * GET: Display subjects list page, or load edit form data.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("edit".equals(action)) {
            // Load subject for editing
            int id = Integer.parseInt(request.getParameter("id"));
            Subject subject = subjectDAO.getById(id);
            request.setAttribute("editSubject", subject);
        } else if ("delete".equals(action)) {
            // Delete subject and redirect
            int id = Integer.parseInt(request.getParameter("id"));
            if (subjectDAO.delete(id)) {
                request.setAttribute("success", "Subject deleted successfully.");
            } else {
                request.setAttribute("error", "Failed to delete subject. It may be referenced by faculty or timetable.");
            }
        }

        // Always load full list
        List<Subject> subjects = subjectDAO.getAll();
        request.setAttribute("subjects", subjects);
        request.getRequestDispatcher("/subjects.jsp").forward(request, response);
    }

    /**
     * POST: Handle add or update subject.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        String name = request.getParameter("subjectName");
        String hoursStr = request.getParameter("weeklyHours");

        // Validate input
        if (name == null || name.trim().isEmpty() || hoursStr == null || hoursStr.trim().isEmpty()) {
            request.setAttribute("error", "All fields are required.");
            doGet(request, response);
            return;
        }

        int hours;
        try {
            hours = Integer.parseInt(hoursStr.trim());
            if (hours < 1 || hours > 30) {
                request.setAttribute("error", "Weekly hours must be between 1 and 30.");
                doGet(request, response);
                return;
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid weekly hours value.");
            doGet(request, response);
            return;
        }

        if ("update".equals(action)) {
            // Update existing subject
            int id = Integer.parseInt(request.getParameter("id"));
            Subject subject = new Subject(id, name.trim(), hours);
            if (subjectDAO.update(subject)) {
                request.setAttribute("success", "Subject updated successfully.");
            } else {
                request.setAttribute("error", "Failed to update subject.");
            }
        } else {
            // Add new subject
            Subject subject = new Subject(0, name.trim(), hours);
            if (subjectDAO.add(subject)) {
                request.setAttribute("success", "Subject added successfully.");
            } else {
                request.setAttribute("error", "Failed to add subject.");
            }
        }

        // Reload list and forward
        List<Subject> subjects = subjectDAO.getAll();
        request.setAttribute("subjects", subjects);
        request.getRequestDispatcher("/subjects.jsp").forward(request, response);
    }
}
