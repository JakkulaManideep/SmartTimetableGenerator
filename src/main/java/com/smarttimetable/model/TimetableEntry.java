package com.smarttimetable.model;

/**
 * Model class representing a single entry in the generated timetable.
 * Links a day + time slot to a subject, faculty, and room.
 * Includes joined display fields for rendering in the timetable grid.
 */
public class TimetableEntry {
    private int id;
    private String dayName;
    private int slotId;
    private int subjectId;
    private int facultyId;
    private int roomId;

    // Joined display fields (populated via JOIN queries)
    private String startTime;
    private String endTime;
    private String subjectName;
    private String facultyName;
    private String roomName;

    // Default constructor
    public TimetableEntry() {}

    // Parameterized constructor (core fields)
    public TimetableEntry(String dayName, int slotId, int subjectId, int facultyId, int roomId) {
        this.dayName = dayName;
        this.slotId = slotId;
        this.subjectId = subjectId;
        this.facultyId = facultyId;
        this.roomId = roomId;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDayName() { return dayName; }
    public void setDayName(String dayName) { this.dayName = dayName; }

    public int getSlotId() { return slotId; }
    public void setSlotId(int slotId) { this.slotId = slotId; }

    public int getSubjectId() { return subjectId; }
    public void setSubjectId(int subjectId) { this.subjectId = subjectId; }

    public int getFacultyId() { return facultyId; }
    public void setFacultyId(int facultyId) { this.facultyId = facultyId; }

    public int getRoomId() { return roomId; }
    public void setRoomId(int roomId) { this.roomId = roomId; }

    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }

    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }

    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }

    public String getFacultyName() { return facultyName; }
    public void setFacultyName(String facultyName) { this.facultyName = facultyName; }

    public String getRoomName() { return roomName; }
    public void setRoomName(String roomName) { this.roomName = roomName; }

    /**
     * Returns formatted slot display string
     */
    public String getSlotDisplay() {
        return startTime + " - " + endTime;
    }

    @Override
    public String toString() {
        return "TimetableEntry{day='" + dayName + "', slot=" + slotId +
               ", subject='" + subjectName + "', faculty='" + facultyName +
               "', room='" + roomName + "'}";
    }
}
