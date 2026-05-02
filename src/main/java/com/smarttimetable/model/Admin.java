package com.smarttimetable.model;

/**
 * Model class representing an Admin user.
 * Used for authentication and session management.
 */
public class Admin {
    private int id;
    private String username;
    private String password;

    // Default constructor
    public Admin() {}

    // Parameterized constructor
    public Admin(int id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    @Override
    public String toString() {
        return "Admin{id=" + id + ", username='" + username + "'}";
    }
}
