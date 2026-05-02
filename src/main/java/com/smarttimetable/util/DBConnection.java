package com.smarttimetable.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Database Connection Utility.
 * Uses H2 embedded database by default (no MySQL install needed).
 * Switch to MySQL by changing the constants below.
 */
public class DBConnection {

    // ===== H2 Embedded Database (default - works out of the box) =====
    private static final String DB_URL = "jdbc:h2:mem:smart_timetable;DB_CLOSE_DELAY=-1;MODE=MySQL";
    private static final String DB_USER = "sa";
    private static final String DB_PASS = "";
    private static final String DB_DRIVER = "org.h2.Driver";

    // ===== MySQL (uncomment below and comment H2 section above for production) =====
    // private static final String DB_URL = "jdbc:mysql://localhost:3306/smart_timetable?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    // private static final String DB_USER = "root";
    // private static final String DB_PASS = "";
    // private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";

    static {
        try {
            Class.forName(DB_DRIVER);
            System.out.println("[DBConnection] JDBC Driver loaded: " + DB_DRIVER);
        } catch (ClassNotFoundException e) {
            System.err.println("[DBConnection] ERROR: JDBC Driver not found!");
            e.printStackTrace();
            throw new RuntimeException("Failed to load JDBC Driver", e);
        }
    }

    /**
     * Returns a new database connection.
     * Caller is responsible for closing the connection.
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }

    /**
     * Safely closes a Connection (null-safe).
     */
    public static void close(Connection conn) {
        if (conn != null) {
            try { conn.close(); } catch (SQLException e) {
                System.err.println("[DBConnection] Error closing connection: " + e.getMessage());
            }
        }
    }

    /**
     * Safely closes an AutoCloseable resource (null-safe).
     */
    public static void close(AutoCloseable resource) {
        if (resource != null) {
            try { resource.close(); } catch (Exception e) {
                System.err.println("[DBConnection] Error closing resource: " + e.getMessage());
            }
        }
    }
}
