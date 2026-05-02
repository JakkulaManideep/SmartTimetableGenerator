package com.smarttimetable.dao;

import com.smarttimetable.model.TimetableEntry;
import com.smarttimetable.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Timetable operations.
 */
public class TimetableDAO {

    public List<TimetableEntry> getAll() {
        List<TimetableEntry> entries = new ArrayList<>();
        String sql = "SELECT t.id, t.day_name, t.slot_id, t.subject_id, t.faculty_id, t.room_id, " +
                     "ts.start_time, ts.end_time, s.subject_name, f.faculty_name, r.room_name " +
                     "FROM timetable t " +
                     "JOIN timeslots ts ON t.slot_id = ts.id " +
                     "JOIN subjects s ON t.subject_id = s.id " +
                     "JOIN faculty f ON t.faculty_id = f.id " +
                     "JOIN rooms r ON t.room_id = r.id " +
                     "ORDER BY ts.start_time, " +
                     "CASE t.day_name WHEN 'Monday' THEN 1 WHEN 'Tuesday' THEN 2 WHEN 'Wednesday' THEN 3 " +
                     "WHEN 'Thursday' THEN 4 WHEN 'Friday' THEN 5 WHEN 'Saturday' THEN 6 ELSE 7 END";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) { entries.add(mapEntry(rs)); }
        } catch (SQLException e) {
            System.err.println("[TimetableDAO] Error fetching timetable: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(rs);
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return entries;
    }

    public List<TimetableEntry> getByFacultyId(int facultyId) {
        List<TimetableEntry> entries = new ArrayList<>();
        String sql = "SELECT t.id, t.day_name, t.slot_id, t.subject_id, t.faculty_id, t.room_id, " +
                     "ts.start_time, ts.end_time, s.subject_name, f.faculty_name, r.room_name " +
                     "FROM timetable t " +
                     "JOIN timeslots ts ON t.slot_id = ts.id " +
                     "JOIN subjects s ON t.subject_id = s.id " +
                     "JOIN faculty f ON t.faculty_id = f.id " +
                     "JOIN rooms r ON t.room_id = r.id " +
                     "WHERE t.faculty_id = ? " +
                     "ORDER BY CASE t.day_name WHEN 'Monday' THEN 1 WHEN 'Tuesday' THEN 2 WHEN 'Wednesday' THEN 3 " +
                     "WHEN 'Thursday' THEN 4 WHEN 'Friday' THEN 5 WHEN 'Saturday' THEN 6 ELSE 7 END, ts.start_time";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, facultyId);
            rs = ps.executeQuery();
            while (rs.next()) { entries.add(mapEntry(rs)); }
        } catch (SQLException e) {
            System.err.println("[TimetableDAO] Error fetching faculty timetable: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(rs);
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return entries;
    }

    public boolean save(TimetableEntry entry) {
        String sql = "INSERT INTO timetable (day_name, slot_id, subject_id, faculty_id, room_id) VALUES (?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, entry.getDayName());
            ps.setInt(2, entry.getSlotId());
            ps.setInt(3, entry.getSubjectId());
            ps.setInt(4, entry.getFacultyId());
            ps.setInt(5, entry.getRoomId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[TimetableDAO] Error saving entry: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return false;
    }

    public boolean saveAll(List<TimetableEntry> entries) {
        String sql = "INSERT INTO timetable (day_name, slot_id, subject_id, faculty_id, room_id) VALUES (?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);
            ps = conn.prepareStatement(sql);
            for (TimetableEntry entry : entries) {
                ps.setString(1, entry.getDayName());
                ps.setInt(2, entry.getSlotId());
                ps.setInt(3, entry.getSubjectId());
                ps.setInt(4, entry.getFacultyId());
                ps.setInt(5, entry.getRoomId());
                ps.addBatch();
            }
            int[] results = ps.executeBatch();
            conn.commit();
            System.out.println("[TimetableDAO] Batch saved " + results.length + " entries");
            return results.length == entries.size();
        } catch (SQLException e) {
            System.err.println("[TimetableDAO] Error batch saving: " + e.getMessage());
            e.printStackTrace();
            try { if (conn != null) conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
        } finally {
            try { if (conn != null) conn.setAutoCommit(true); } catch (SQLException ex) { ex.printStackTrace(); }
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return false;
    }

    public boolean clearAll() {
        String sql = "DELETE FROM timetable";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("[TimetableDAO] Error clearing: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return false;
    }

    public int getCount() {
        String sql = "SELECT COUNT(*) FROM timetable";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("[TimetableDAO] Error counting: " + e.getMessage());
        } finally {
            DBConnection.close(rs);
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return 0;
    }

    private TimetableEntry mapEntry(ResultSet rs) throws SQLException {
        TimetableEntry e = new TimetableEntry();
        e.setId(rs.getInt("id"));
        e.setDayName(rs.getString("day_name"));
        e.setSlotId(rs.getInt("slot_id"));
        e.setSubjectId(rs.getInt("subject_id"));
        e.setFacultyId(rs.getInt("faculty_id"));
        e.setRoomId(rs.getInt("room_id"));
        e.setStartTime(rs.getString("start_time"));
        e.setEndTime(rs.getString("end_time"));
        e.setSubjectName(rs.getString("subject_name"));
        e.setFacultyName(rs.getString("faculty_name"));
        e.setRoomName(rs.getString("room_name"));
        return e;
    }
}
