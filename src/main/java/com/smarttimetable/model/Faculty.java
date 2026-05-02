package com.smarttimetable.model;

/**
 * Model class representing a Faculty member.
 * Each faculty is assigned to one subject.
 */
public class Faculty {
    private int id;
    private String facultyName;
    private int subjectId;
    // Transient field for display purposes (joined from subjects table)
    private String subjectName;

    // Default constructor
    public Faculty() {}

    // Parameterized constructor
    public Faculty(int id, String facultyName, int subjectId) {
        this.id = id;
        this.facultyName = facultyName;
        this.subjectId = subjectId;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFacultyName() { return facultyName; }
    public void setFacultyName(String facultyName) { this.facultyName = facultyName; }

    public int getSubjectId() { return subjectId; }
    public void setSubjectId(int subjectId) { this.subjectId = subjectId; }

    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }

    @Override
    public String toString() {
        return "Faculty{id=" + id + ", name='" + facultyName + "', subjectId=" + subjectId + "}";
    }
}
