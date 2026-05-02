-- ============================================================
-- Smart Timetable Generator - Database Schema
-- Run this script in MySQL to set up the database
-- ============================================================

CREATE DATABASE IF NOT EXISTS smart_timetable;
USE smart_timetable;

-- Admin table for authentication
CREATE TABLE IF NOT EXISTS admin (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

-- Subjects table
CREATE TABLE IF NOT EXISTS subjects (
    id INT PRIMARY KEY AUTO_INCREMENT,
    subject_name VARCHAR(100) NOT NULL,
    weekly_hours INT NOT NULL DEFAULT 1
);

-- Faculty table with foreign key to subjects
CREATE TABLE IF NOT EXISTS faculty (
    id INT PRIMARY KEY AUTO_INCREMENT,
    faculty_name VARCHAR(100) NOT NULL,
    subject_id INT,
    FOREIGN KEY (subject_id) REFERENCES subjects(id) ON DELETE SET NULL
);

-- Rooms table
CREATE TABLE IF NOT EXISTS rooms (
    id INT PRIMARY KEY AUTO_INCREMENT,
    room_name VARCHAR(50) NOT NULL,
    room_type VARCHAR(50) NOT NULL DEFAULT 'Classroom'
);

-- Time slots table
CREATE TABLE IF NOT EXISTS timeslots (
    id INT PRIMARY KEY AUTO_INCREMENT,
    start_time VARCHAR(20) NOT NULL,
    end_time VARCHAR(20) NOT NULL
);

-- Generated timetable entries
CREATE TABLE IF NOT EXISTS timetable (
    id INT PRIMARY KEY AUTO_INCREMENT,
    day_name VARCHAR(20) NOT NULL,
    slot_id INT NOT NULL,
    subject_id INT NOT NULL,
    faculty_id INT NOT NULL,
    room_id INT NOT NULL,
    FOREIGN KEY (slot_id) REFERENCES timeslots(id) ON DELETE CASCADE,
    FOREIGN KEY (subject_id) REFERENCES subjects(id) ON DELETE CASCADE,
    FOREIGN KEY (faculty_id) REFERENCES faculty(id) ON DELETE CASCADE,
    FOREIGN KEY (room_id) REFERENCES rooms(id) ON DELETE CASCADE
);

-- ============================================================
-- Insert default admin (username: admin, password: admin123)
-- ============================================================
INSERT INTO admin (username, password) VALUES ('admin', 'admin123');

-- ============================================================
-- Insert sample time slots
-- ============================================================
INSERT INTO timeslots (start_time, end_time) VALUES
('09:00', '10:00'),
('10:00', '11:00'),
('11:00', '12:00'),
('12:00', '01:00'),
('02:00', '03:00'),
('03:00', '04:00');

-- ============================================================
-- Insert sample subjects
-- ============================================================
INSERT INTO subjects (subject_name, weekly_hours) VALUES
('Mathematics', 5),
('Physics', 4),
('Computer Science', 5),
('English', 3),
('Electronics', 4);

-- ============================================================
-- Insert sample rooms
-- ============================================================
INSERT INTO rooms (room_name, room_type) VALUES
('Room 101', 'Classroom'),
('Room 102', 'Classroom'),
('Lab A', 'Lab'),
('Lab B', 'Lab'),
('Room 201', 'Classroom');

-- ============================================================
-- Insert sample faculty
-- ============================================================
INSERT INTO faculty (faculty_name, subject_id) VALUES
('Dr. Sharma', 1),
('Prof. Verma', 2),
('Dr. Patel', 3),
('Ms. Gupta', 4),
('Mr. Singh', 5);
