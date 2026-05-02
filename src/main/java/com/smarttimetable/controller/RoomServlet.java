package com.smarttimetable.controller;

import com.smarttimetable.dao.RoomDAO;
import com.smarttimetable.model.Room;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet handling Room CRUD operations.
 * GET: Lists all rooms or loads one for editing.
 * POST: Handles add, update, and delete actions.
 */
public class RoomServlet extends HttpServlet {

    private RoomDAO roomDAO;

    @Override
    public void init() throws ServletException {
        roomDAO = new RoomDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("edit".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            Room room = roomDAO.getById(id);
            request.setAttribute("editRoom", room);
        } else if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            if (roomDAO.delete(id)) {
                request.setAttribute("success", "Room deleted successfully.");
            } else {
                request.setAttribute("error", "Failed to delete room. It may be referenced in the timetable.");
            }
        }

        List<Room> rooms = roomDAO.getAll();
        request.setAttribute("rooms", rooms);
        request.getRequestDispatcher("/rooms.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        String name = request.getParameter("roomName");
        String type = request.getParameter("roomType");

        // Validate input
        if (name == null || name.trim().isEmpty() || type == null || type.trim().isEmpty()) {
            request.setAttribute("error", "All fields are required.");
            doGet(request, response);
            return;
        }

        // Validate room type
        if (!"Classroom".equals(type) && !"Lab".equals(type)) {
            request.setAttribute("error", "Room type must be either Classroom or Lab.");
            doGet(request, response);
            return;
        }

        if ("update".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            Room room = new Room(id, name.trim(), type);
            if (roomDAO.update(room)) {
                request.setAttribute("success", "Room updated successfully.");
            } else {
                request.setAttribute("error", "Failed to update room.");
            }
        } else {
            Room room = new Room(0, name.trim(), type);
            if (roomDAO.add(room)) {
                request.setAttribute("success", "Room added successfully.");
            } else {
                request.setAttribute("error", "Failed to add room.");
            }
        }

        List<Room> rooms = roomDAO.getAll();
        request.setAttribute("rooms", rooms);
        request.getRequestDispatcher("/rooms.jsp").forward(request, response);
    }
}
