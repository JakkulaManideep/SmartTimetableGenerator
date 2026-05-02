package com.smarttimetable.controller;

import com.smarttimetable.dao.TimeSlotDAO;
import com.smarttimetable.model.TimeSlot;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet handling TimeSlot CRUD operations.
 * GET: Lists all time slots or loads one for editing.
 * POST: Handles add, update, and delete actions.
 */
public class TimeSlotServlet extends HttpServlet {

    private TimeSlotDAO timeSlotDAO;

    @Override
    public void init() throws ServletException {
        timeSlotDAO = new TimeSlotDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("edit".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            TimeSlot slot = timeSlotDAO.getById(id);
            request.setAttribute("editSlot", slot);
        } else if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            if (timeSlotDAO.delete(id)) {
                request.setAttribute("success", "Time slot deleted successfully.");
            } else {
                request.setAttribute("error", "Failed to delete time slot. It may be referenced in the timetable.");
            }
        }

        List<TimeSlot> slots = timeSlotDAO.getAll();
        request.setAttribute("slots", slots);
        request.getRequestDispatcher("/slots.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        String startTime = request.getParameter("startTime");
        String endTime = request.getParameter("endTime");

        // Validate input
        if (startTime == null || startTime.trim().isEmpty() ||
            endTime == null || endTime.trim().isEmpty()) {
            request.setAttribute("error", "Both start time and end time are required.");
            doGet(request, response);
            return;
        }

        if ("update".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            TimeSlot slot = new TimeSlot(id, startTime.trim(), endTime.trim());
            if (timeSlotDAO.update(slot)) {
                request.setAttribute("success", "Time slot updated successfully.");
            } else {
                request.setAttribute("error", "Failed to update time slot.");
            }
        } else {
            TimeSlot slot = new TimeSlot(0, startTime.trim(), endTime.trim());
            if (timeSlotDAO.add(slot)) {
                request.setAttribute("success", "Time slot added successfully.");
            } else {
                request.setAttribute("error", "Failed to add time slot.");
            }
        }

        List<TimeSlot> slots = timeSlotDAO.getAll();
        request.setAttribute("slots", slots);
        request.getRequestDispatcher("/slots.jsp").forward(request, response);
    }
}
