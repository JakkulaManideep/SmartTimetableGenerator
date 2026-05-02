package com.smarttimetable.dao;

import com.smarttimetable.model.Room;
import com.smarttimetable.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Room CRUD operations.
 */
public class RoomDAO {

    /**
     * Retrieves all rooms from the database.
     */
    public List<Room> getAll() {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT id, room_name, room_type FROM rooms ORDER BY id";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Room r = new Room();
                r.setId(rs.getInt("id"));
                r.setRoomName(rs.getString("room_name"));
                r.setRoomType(rs.getString("room_type"));
                rooms.add(r);
            }
        } catch (SQLException e) {
            System.err.println("[RoomDAO] Error fetching rooms: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(rs);
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return rooms;
    }

    /**
     * Retrieves a single room by ID.
     */
    public Room getById(int id) {
        String sql = "SELECT id, room_name, room_type FROM rooms WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                Room r = new Room();
                r.setId(rs.getInt("id"));
                r.setRoomName(rs.getString("room_name"));
                r.setRoomType(rs.getString("room_type"));
                return r;
            }
        } catch (SQLException e) {
            System.err.println("[RoomDAO] Error fetching room by ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(rs);
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return null;
    }

    /**
     * Adds a new room.
     */
    public boolean add(Room room) {
        String sql = "INSERT INTO rooms (room_name, room_type) VALUES (?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, room.getRoomName());
            ps.setString(2, room.getRoomType());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[RoomDAO] Error adding room: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return false;
    }

    /**
     * Updates an existing room.
     */
    public boolean update(Room room) {
        String sql = "UPDATE rooms SET room_name = ?, room_type = ? WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, room.getRoomName());
            ps.setString(2, room.getRoomType());
            ps.setInt(3, room.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[RoomDAO] Error updating room: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return false;
    }

    /**
     * Deletes a room by ID.
     */
    public boolean delete(int id) {
        String sql = "DELETE FROM rooms WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[RoomDAO] Error deleting room: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return false;
    }

    /**
     * Returns the total count of rooms.
     */
    public int getCount() {
        String sql = "SELECT COUNT(*) FROM rooms";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("[RoomDAO] Error counting rooms: " + e.getMessage());
        } finally {
            DBConnection.close(rs);
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return 0;
    }
}
