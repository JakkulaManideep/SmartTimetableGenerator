package com.smarttimetable.dao;

import com.smarttimetable.model.Admin;
import com.smarttimetable.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Data Access Object for Admin authentication.
 * Handles login validation against the database.
 */
public class AdminDAO {

    /**
     * Authenticates an admin user by username and password.
     *
     * @param username the admin username
     * @param password the admin password
     * @return Admin object if credentials match, null otherwise
     */
    public Admin authenticate(String username, String password) {
        String sql = "SELECT id, username, password FROM admin WHERE username = ? AND password = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            rs = ps.executeQuery();

            if (rs.next()) {
                Admin admin = new Admin();
                admin.setId(rs.getInt("id"));
                admin.setUsername(rs.getString("username"));
                admin.setPassword(rs.getString("password"));
                return admin;
            }
        } catch (SQLException e) {
            System.err.println("[AdminDAO] Authentication error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(rs);
            DBConnection.close(ps);
            DBConnection.close(conn);
        }
        return null;
    }
}
