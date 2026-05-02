package com.smarttimetable.model;

/**
 * Model class representing a Time Slot.
 * Defines a period in the day (e.g., 09:00 - 10:00).
 */
public class TimeSlot {
    private int id;
    private String startTime;
    private String endTime;

    // Default constructor
    public TimeSlot() {}

    // Parameterized constructor
    public TimeSlot(int id, String startTime, String endTime) {
        this.id = id;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }

    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }

    /**
     * Returns formatted display string (e.g., "09:00 - 10:00")
     */
    public String getDisplayTime() {
        return startTime + " - " + endTime;
    }

    @Override
    public String toString() {
        return "TimeSlot{id=" + id + ", time='" + startTime + "-" + endTime + "'}";
    }
}
