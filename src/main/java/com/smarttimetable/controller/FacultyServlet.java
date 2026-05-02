package com.smarttimetable.controller;

import com.smarttimetable.dao.FacultyDAO;
import com.smarttimetable.dao.SubjectDAO;
import com.smarttimetable.model.Faculty;
import com.smarttimetable.model.Subject;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet handling Faculty CRUD operations.
 * GET: Lists all faculty or loads one for editing.
 * POST: Handles add, update, and delete actions.
 */
public class FacultyServlet extends HttpServlet {

    private FacultyDAO facultyDAO;
    private SubjectDAO subjectDAO;

    @Override
    public void init() throws ServletException {
        facultyDAO = new FacultyDAO();
        subjectDAO = new SubjectDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("edit".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            Faculty faculty = facultyDAO.getById(id);
            request.setAttribute("editFaculty", faculty);
        } else if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            if (facultyDAO.delete(id)) {
                request.setAttribute("success", "Faculty deleted successfully.");
            } else {
                request.setAttribute("error", "Failed to delete faculty. It may be referenced in the timetable.");
            }
        }

        // Load subjects dropdown and faculty list
        List<Subject> subjects = subjectDAO.getAll();
        List<Faculty> facultyList = facultyDAO.getAll();
        request.setAttribute("subjects", subjects);
        request.setAttribute("facultyList", facultyList);
        request.getRequestDispatcher("/faculty.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        String name = request.getParameter("facultyName");
        String subjectIdStr = request.getParameter("subjectId");

        // Validate input
        if (name == null || name.trim().isEmpty() || subjectIdStr == null || subjectIdStr.trim().isEmpty()) {
            request.setAttribute("error", "All fields are required.");
            doGet(request, response);
            return;
        }

        int subjectId;
        try {
            subjectId = Integer.parseInt(subjectIdStr.trim());
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid subject selection.");
            doGet(request, response);
            return;
        }

        if ("update".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            Faculty faculty = new Faculty(id, name.trim(), subjectId);
            if (facultyDAO.update(faculty)) {
                request.setAttribute("success", "Faculty updated successfully.");
            } else {
                request.setAttribute("error", "Failed to update faculty.");
            }
        } else {
            Faculty faculty = new Faculty(0, name.trim(), subjectId);
            if (facultyDAO.add(faculty)) {
                request.setAttribute("success", "Faculty added successfully.");
            } else {
                request.setAttribute("error", "Failed to add faculty.");
            }
        }

        // Reload data and forward
        List<Subject> subjects = subjectDAO.getAll();
        List<Faculty> facultyList = facultyDAO.getAll();
        request.setAttribute("subjects", subjects);
        request.setAttribute("facultyList", facultyList);
        request.getRequestDispatcher("/faculty.jsp").forward(request, response);
    }
}
