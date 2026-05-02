package com.smarttimetable.model;

/**
 * Model class representing a Subject.
 * Each subject has a name and weekly hour requirement.
 */
public class Subject {
    private int id;
    private String subjectName;
    private int weeklyHours;

    // Default constructor
    public Subject() {}

    // Parameterized constructor
    public Subject(int id, String subjectName, int weeklyHours) {
        this.id = id;
        this.subjectName = subjectName;
        this.weeklyHours = weeklyHours;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }

    public int getWeeklyHours() { return weeklyHours; }
    public void setWeeklyHours(int weeklyHours) { this.weeklyHours = weeklyHours; }

    @Override
    public String toString() {
        return "Subject{id=" + id + ", name='" + subjectName + "', hours=" + weeklyHours + "}";
    }
}
