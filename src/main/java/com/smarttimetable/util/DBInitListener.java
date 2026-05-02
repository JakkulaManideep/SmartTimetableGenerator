package com.smarttimetable.util;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Initializes H2 database tables and sample data on app startup.
 */
public class DBInitListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("[DBInit] Initializing database tables...");
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();

            execute(conn, "CREATE TABLE IF NOT EXISTS admin (id INT PRIMARY KEY AUTO_INCREMENT, username VARCHAR(50) NOT NULL, password VARCHAR(100) NOT NULL)");
            execute(conn, "CREATE TABLE IF NOT EXISTS subjects (id INT PRIMARY KEY AUTO_INCREMENT, subject_name VARCHAR(100) NOT NULL, weekly_hours INT NOT NULL DEFAULT 1)");
            execute(conn, "CREATE TABLE IF NOT EXISTS faculty (id INT PRIMARY KEY AUTO_INCREMENT, faculty_name VARCHAR(100) NOT NULL, subject_id INT)");
            execute(conn, "CREATE TABLE IF NOT EXISTS rooms (id INT PRIMARY KEY AUTO_INCREMENT, room_name VARCHAR(50) NOT NULL, room_type VARCHAR(50) NOT NULL DEFAULT 'Classroom')");
            execute(conn, "CREATE TABLE IF NOT EXISTS timeslots (id INT PRIMARY KEY AUTO_INCREMENT, start_time VARCHAR(20) NOT NULL, end_time VARCHAR(20) NOT NULL)");
            execute(conn, "CREATE TABLE IF NOT EXISTS timetable (id INT PRIMARY KEY AUTO_INCREMENT, day_name VARCHAR(20) NOT NULL, slot_id INT NOT NULL, subject_id INT NOT NULL, faculty_id INT NOT NULL, room_id INT NOT NULL)");

            execute(conn, "MERGE INTO admin (id, username, password) KEY(id) VALUES (1, 'admin', 'admin123')");
            execute(conn, "MERGE INTO subjects (id, subject_name, weekly_hours) KEY(id) VALUES (1, 'Mathematics', 5)");
            execute(conn, "MERGE INTO subjects (id, subject_name, weekly_hours) KEY(id) VALUES (2, 'Physics', 4)");
            execute(conn, "MERGE INTO subjects (id, subject_name, weekly_hours) KEY(id) VALUES (3, 'Computer Science', 5)");
            execute(conn, "MERGE INTO subjects (id, subject_name, weekly_hours) KEY(id) VALUES (4, 'English', 3)");
            execute(conn, "MERGE INTO subjects (id, subject_name, weekly_hours) KEY(id) VALUES (5, 'Electronics', 4)");
            execute(conn, "MERGE INTO rooms (id, room_name, room_type) KEY(id) VALUES (1, 'Room 101', 'Classroom')");
            execute(conn, "MERGE INTO rooms (id, room_name, room_type) KEY(id) VALUES (2, 'Room 102', 'Classroom')");
            execute(conn, "MERGE INTO rooms (id, room_name, room_type) KEY(id) VALUES (3, 'Lab A', 'Lab')");
            execute(conn, "MERGE INTO rooms (id, room_name, room_type) KEY(id) VALUES (4, 'Lab B', 'Lab')");
            execute(conn, "MERGE INTO rooms (id, room_name, room_type) KEY(id) VALUES (5, 'Room 201', 'Classroom')");
            execute(conn, "MERGE INTO timeslots (id, start_time, end_time) KEY(id) VALUES (1, '09:00', '10:00')");
            execute(conn, "MERGE INTO timeslots (id, start_time, end_time) KEY(id) VALUES (2, '10:00', '11:00')");
            execute(conn, "MERGE INTO timeslots (id, start_time, end_time) KEY(id) VALUES (3, '11:00', '12:00')");
            execute(conn, "MERGE INTO timeslots (id, start_time, end_time) KEY(id) VALUES (4, '12:00', '01:00')");
            execute(conn, "MERGE INTO timeslots (id, start_time, end_time) KEY(id) VALUES (5, '02:00', '03:00')");
            execute(conn, "MERGE INTO timeslots (id, start_time, end_time) KEY(id) VALUES (6, '03:00', '04:00')");
            execute(conn, "MERGE INTO faculty (id, faculty_name, subject_id) KEY(id) VALUES (1, 'Dr. Sharma', 1)");
            execute(conn, "MERGE INTO faculty (id, faculty_name, subject_id) KEY(id) VALUES (2, 'Prof. Verma', 2)");
            execute(conn, "MERGE INTO faculty (id, faculty_name, subject_id) KEY(id) VALUES (3, 'Dr. Patel', 3)");
            execute(conn, "MERGE INTO faculty (id, faculty_name, subject_id) KEY(id) VALUES (4, 'Ms. Gupta', 4)");
            execute(conn, "MERGE INTO faculty (id, faculty_name, subject_id) KEY(id) VALUES (5, 'Mr. Singh', 5)");

            System.out.println("[DBInit] Database initialized successfully with sample data.");
        } catch (SQLException e) {
            System.err.println("[DBInit] ERROR: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DBConnection.close(conn);
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {}

    private void execute(Connection conn, String sql) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.executeUpdate();
        }
    }
}
