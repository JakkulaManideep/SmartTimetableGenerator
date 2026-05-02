package com.smarttimetable.model;

/**
 * Model class representing a Room.
 * Rooms can be of type Classroom or Lab.
 */
public class Room {
    private int id;
    private String roomName;
    private String roomType; // "Classroom" or "Lab"

    // Default constructor
    public Room() {}

    // Parameterized constructor
    public Room(int id, String roomName, String roomType) {
        this.id = id;
        this.roomName = roomName;
        this.roomType = roomType;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getRoomName() { return roomName; }
    public void setRoomName(String roomName) { this.roomName = roomName; }

    public String getRoomType() { return roomType; }
    public void setRoomType(String roomType) { this.roomType = roomType; }

    @Override
    public String toString() {
        return "Room{id=" + id + ", name='" + roomName + "', type='" + roomType + "'}";
    }
}
