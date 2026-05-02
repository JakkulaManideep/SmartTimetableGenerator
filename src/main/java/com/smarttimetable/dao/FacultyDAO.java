package com.smarttimetable.dao;

import com.smarttimetable.model.Faculty;
import com.smarttimetable.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Faculty CRUD operations.
 * Includes JOIN with subjects table for display purposes.
 */
public class FacultyDAO {

    /**
     * Retrieves all faculty members with their assigned subject names.
     */
    public List<Faculty> getAll() {
        List<Faculty> list = new ArrayList<>();
        String sql = "SELECT f.id, f.faculty_name, f.subject_id, s.subject_name " +
                     "FROM faculty f LEFT JOIN subjects s ON f.subject_id = s.id ORDER BY f.id";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Faculty f = new Faculty();
                f.setId(rs.getInt("id"));
                f.setFacultyName(rs.getString("faculty_name"));
                f.setSubjectId(rs.getInt("subject_id"));
                f.setSubjectName(rs.getString("subject_name"));
                list.add(f);
            }
        } catch (SQLException e) {
            System.err.println("[FacultyDAO] Error fetching faculty: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(rs);
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return list;
    }

    /**
     * Retrieves a single faculty member by ID.
     */
    public Faculty getById(int id) {
        String sql = "SELECT f.id, f.faculty_name, f.subject_id, s.subject_name " +
                     "FROM faculty f LEFT JOIN subjects s ON f.subject_id = s.id WHERE f.id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                Faculty f = new Faculty();
                f.setId(rs.getInt("id"));
                f.setFacultyName(rs.getString("faculty_name"));
                f.setSubjectId(rs.getInt("subject_id"));
                f.setSubjectName(rs.getString("subject_name"));
                return f;
            }
        } catch (SQLException e) {
            System.err.println("[FacultyDAO] Error fetching faculty by ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(rs);
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return null;
    }

    /**
     * Gets all faculty assigned to a specific subject.
     */
    public List<Faculty> getBySubjectId(int subjectId) {
        List<Faculty> list = new ArrayList<>();
        String sql = "SELECT f.id, f.faculty_name, f.subject_id, s.subject_name " +
                     "FROM faculty f LEFT JOIN subjects s ON f.subject_id = s.id WHERE f.subject_id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, subjectId);
            rs = ps.executeQuery();

            while (rs.next()) {
                Faculty f = new Faculty();
                f.setId(rs.getInt("id"));
                f.setFacultyName(rs.getString("faculty_name"));
                f.setSubjectId(rs.getInt("subject_id"));
                f.setSubjectName(rs.getString("subject_name"));
                list.add(f);
            }
        } catch (SQLException e) {
            System.err.println("[FacultyDAO] Error fetching faculty by subject: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(rs);
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return list;
    }

    /**
     * Adds a new faculty member.
     */
    public boolean add(Faculty faculty) {
        String sql = "INSERT INTO faculty (faculty_name, subject_id) VALUES (?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, faculty.getFacultyName());
            ps.setInt(2, faculty.getSubjectId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[FacultyDAO] Error adding faculty: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return false;
    }

    /**
     * Updates an existing faculty member.
     */
    public boolean update(Faculty faculty) {
        String sql = "UPDATE faculty SET faculty_name = ?, subject_id = ? WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, faculty.getFacultyName());
            ps.setInt(2, faculty.getSubjectId());
            ps.setInt(3, faculty.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[FacultyDAO] Error updating faculty: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return false;
    }

    /**
     * Deletes a faculty member by ID.
     */
    public boolean delete(int id) {
        String sql = "DELETE FROM faculty WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[FacultyDAO] Error deleting faculty: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return false;
    }

    /**
     * Returns the total count of faculty members.
     */
    public int getCount() {
        String sql = "SELECT COUNT(*) FROM faculty";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("[FacultyDAO] Error counting faculty: " + e.getMessage());
        } finally {
            DBConnection.close(rs);
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return 0;
    }
}
