package com.smarttimetable.dao;

import com.smarttimetable.model.TimeSlot;
import com.smarttimetable.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for TimeSlot CRUD operations.
 */
public class TimeSlotDAO {

    /**
     * Retrieves all time slots, ordered by start time.
     */
    public List<TimeSlot> getAll() {
        List<TimeSlot> slots = new ArrayList<>();
        String sql = "SELECT id, start_time, end_time FROM timeslots ORDER BY start_time";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                TimeSlot ts = new TimeSlot();
                ts.setId(rs.getInt("id"));
                ts.setStartTime(rs.getString("start_time"));
                ts.setEndTime(rs.getString("end_time"));
                slots.add(ts);
            }
        } catch (SQLException e) {
            System.err.println("[TimeSlotDAO] Error fetching time slots: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(rs);
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return slots;
    }

    /**
     * Retrieves a single time slot by ID.
     */
    public TimeSlot getById(int id) {
        String sql = "SELECT id, start_time, end_time FROM timeslots WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                TimeSlot ts = new TimeSlot();
                ts.setId(rs.getInt("id"));
                ts.setStartTime(rs.getString("start_time"));
                ts.setEndTime(rs.getString("end_time"));
                return ts;
            }
        } catch (SQLException e) {
            System.err.println("[TimeSlotDAO] Error fetching time slot by ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(rs);
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return null;
    }

    /**
     * Adds a new time slot.
     */
    public boolean add(TimeSlot slot) {
        String sql = "INSERT INTO timeslots (start_time, end_time) VALUES (?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, slot.getStartTime());
            ps.setString(2, slot.getEndTime());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[TimeSlotDAO] Error adding time slot: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return false;
    }

    /**
     * Updates an existing time slot.
     */
    public boolean update(TimeSlot slot) {
        String sql = "UPDATE timeslots SET start_time = ?, end_time = ? WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, slot.getStartTime());
            ps.setString(2, slot.getEndTime());
            ps.setInt(3, slot.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[TimeSlotDAO] Error updating time slot: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return false;
    }

    /**
     * Deletes a time slot by ID.
     */
    public boolean delete(int id) {
        String sql = "DELETE FROM timeslots WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[TimeSlotDAO] Error deleting time slot: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return false;
    }

    /**
     * Returns the total count of time slots.
     */
    public int getCount() {
        String sql = "SELECT COUNT(*) FROM timeslots";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("[TimeSlotDAO] Error counting time slots: " + e.getMessage());
        } finally {
            DBConnection.close(rs);
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return 0;
    }
}
