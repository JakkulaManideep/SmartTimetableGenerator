package com.smarttimetable.dao;

import com.smarttimetable.model.Subject;
import com.smarttimetable.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Subject CRUD operations.
 */
public class SubjectDAO {

    /**
     * Retrieves all subjects from the database.
     */
    public List<Subject> getAll() {
        List<Subject> subjects = new ArrayList<>();
        String sql = "SELECT id, subject_name, weekly_hours FROM subjects ORDER BY id";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Subject s = new Subject();
                s.setId(rs.getInt("id"));
                s.setSubjectName(rs.getString("subject_name"));
                s.setWeeklyHours(rs.getInt("weekly_hours"));
                subjects.add(s);
            }
        } catch (SQLException e) {
            System.err.println("[SubjectDAO] Error fetching subjects: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(rs);
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return subjects;
    }

    /**
     * Retrieves a single subject by ID.
     */
    public Subject getById(int id) {
        String sql = "SELECT id, subject_name, weekly_hours FROM subjects WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                Subject s = new Subject();
                s.setId(rs.getInt("id"));
                s.setSubjectName(rs.getString("subject_name"));
                s.setWeeklyHours(rs.getInt("weekly_hours"));
                return s;
            }
        } catch (SQLException e) {
            System.err.println("[SubjectDAO] Error fetching subject by ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(rs);
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return null;
    }

    /**
     * Adds a new subject to the database.
     */
    public boolean add(Subject subject) {
        String sql = "INSERT INTO subjects (subject_name, weekly_hours) VALUES (?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, subject.getSubjectName());
            ps.setInt(2, subject.getWeeklyHours());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[SubjectDAO] Error adding subject: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return false;
    }

    /**
     * Updates an existing subject.
     */
    public boolean update(Subject subject) {
        String sql = "UPDATE subjects SET subject_name = ?, weekly_hours = ? WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, subject.getSubjectName());
            ps.setInt(2, subject.getWeeklyHours());
            ps.setInt(3, subject.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[SubjectDAO] Error updating subject: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return false;
    }

    /**
     * Deletes a subject by ID.
     */
    public boolean delete(int id) {
        String sql = "DELETE FROM subjects WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[SubjectDAO] Error deleting subject: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return false;
    }

    /**
     * Returns the total count of subjects.
     */
    public int getCount() {
        String sql = "SELECT COUNT(*) FROM subjects";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("[SubjectDAO] Error counting subjects: " + e.getMessage());
        } finally {
            DBConnection.close(rs);
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return 0;
    }
}
