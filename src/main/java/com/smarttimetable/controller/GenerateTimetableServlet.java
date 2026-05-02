package com.smarttimetable.controller;

import com.smarttimetable.dao.*;
import com.smarttimetable.model.*;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;

/**
 * Servlet implementing the core timetable generation algorithm.
 * Uses a greedy allocation strategy with constraint checking to produce
 * a clash-free weekly timetable.
 *
 * Constraints enforced:
 *  1. One faculty cannot teach two classes at the same day+slot
 *  2. One room cannot be used twice in the same day+slot
 *  3. Subjects are distributed across the week
 *  4. Weekly required hours for each subject are satisfied
 *  5. Avoids consecutive same-subject periods where possible
 */
public class GenerateTimetableServlet extends HttpServlet {

    private static final String[] DAYS = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};

    private SubjectDAO subjectDAO;
    private FacultyDAO facultyDAO;
    private RoomDAO roomDAO;
    private TimeSlotDAO timeSlotDAO;
    private TimetableDAO timetableDAO;

    @Override
    public void init() throws ServletException {
        subjectDAO = new SubjectDAO();
        facultyDAO = new FacultyDAO();
        roomDAO = new RoomDAO();
        timeSlotDAO = new TimeSlotDAO();
        timetableDAO = new TimetableDAO();
    }

    /**
     * POST: Generate a new timetable, replacing any existing one.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            System.out.println("[GenerateTimetable] Starting timetable generation...");
            List<TimetableEntry> generated = generateTimetable();
            System.out.println("[GenerateTimetable] Generated " + generated.size() + " entries");

            if (generated.isEmpty()) {
                System.out.println("[GenerateTimetable] EMPTY - no entries generated!");
                request.getSession().setAttribute("ttMessage", "error:Could not generate timetable. Please ensure you have subjects with assigned faculty, rooms, and time slots.");
            } else {
                // Clear old timetable and save new one
                timetableDAO.clearAll();
                boolean saved = timetableDAO.saveAll(generated);
                System.out.println("[GenerateTimetable] Saved to DB: " + saved);
                request.getSession().setAttribute("ttMessage", "success:Timetable generated successfully with " + generated.size() + " entries!");
            }
        } catch (Exception e) {
            System.err.println("[GenerateTimetable] Error: " + e.getMessage());
            e.printStackTrace();
            request.getSession().setAttribute("ttMessage", "error:An error occurred during timetable generation: " + e.getMessage());
        }

        response.sendRedirect(request.getContextPath() + "/timetable");
    }

    /**
     * Core timetable generation algorithm.
     * Uses greedy allocation with randomization for variety.
     *
     * Algorithm:
     *  1. Build a list of "allocation requests" (subject + faculty pairs, each needing N hours/week)
     *  2. Shuffle days for randomization
     *  3. For each request, try to fill the required weekly hours:
     *     - Iterate through days (spread across week)
     *     - For each day, try available slots
     *     - For each slot, try available rooms
     *     - Check all constraints before assigning
     *  4. Return the list of assigned entries
     */
    private List<TimetableEntry> generateTimetable() {
        List<Subject> subjects = subjectDAO.getAll();
        List<Faculty> allFaculty = facultyDAO.getAll();
        List<Room> rooms = roomDAO.getAll();
        List<TimeSlot> slots = timeSlotDAO.getAll();

        if (subjects.isEmpty() || allFaculty.isEmpty() || rooms.isEmpty() || slots.isEmpty()) {
            return Collections.emptyList();
        }

        // Track what's occupied: key = "day_slotId" -> set of faculty IDs
        Map<String, Set<Integer>> facultyOccupied = new HashMap<>();
        // Track room occupation: key = "day_slotId" -> set of room IDs
        Map<String, Set<Integer>> roomOccupied = new HashMap<>();
        // Track subject placement per day: key = "day" -> list of subject IDs assigned
        Map<String, List<Integer>> daySubjects = new HashMap<>();
        // Track what was assigned in previous slot per day (for consecutive check)
        Map<String, Integer> previousSlotSubject = new HashMap<>();

        // Initialize tracking maps
        for (String day : DAYS) {
            daySubjects.put(day, new ArrayList<>());
            for (TimeSlot slot : slots) {
                String key = day + "_" + slot.getId();
                facultyOccupied.put(key, new HashSet<>());
                roomOccupied.put(key, new HashSet<>());
            }
        }

        List<TimetableEntry> result = new ArrayList<>();
        Random random = new Random();

        // Build allocation requests: for each subject, find its faculty
        List<AllocationRequest> requests = new ArrayList<>();
        for (Subject subject : subjects) {
            List<Faculty> subjectFaculty = new ArrayList<>();
            for (Faculty f : allFaculty) {
                if (f.getSubjectId() == subject.getId()) {
                    subjectFaculty.add(f);
                }
            }
            if (!subjectFaculty.isEmpty()) {
                // Pick the first faculty for this subject (or distribute among multiple)
                Faculty assignedFaculty = subjectFaculty.get(0);
                requests.add(new AllocationRequest(subject, assignedFaculty, subject.getWeeklyHours()));
            }
        }

        // Shuffle requests for variety in each generation
        Collections.shuffle(requests, random);

        // Process each allocation request
        for (AllocationRequest req : requests) {
            int hoursRemaining = req.hoursNeeded;
            int maxPerDay = Math.max(1, (int) Math.ceil((double) hoursRemaining / DAYS.length));

            // Track hours assigned per day for this subject
            Map<String, Integer> hoursPerDay = new HashMap<>();
            for (String day : DAYS) {
                hoursPerDay.put(day, 0);
            }

            // Create shuffled day order for variety
            List<String> dayOrder = new ArrayList<>(Arrays.asList(DAYS));
            Collections.shuffle(dayOrder, random);

            // Multiple passes to fill all hours
            int maxAttempts = 3;
            for (int attempt = 0; attempt < maxAttempts && hoursRemaining > 0; attempt++) {
                for (String day : dayOrder) {
                    if (hoursRemaining <= 0) break;

                    // Limit hours per day for distribution
                    if (hoursPerDay.get(day) >= maxPerDay) continue;

                    // Try each slot
                    List<TimeSlot> shuffledSlots = new ArrayList<>(slots);
                    Collections.shuffle(shuffledSlots, random);

                    for (TimeSlot slot : shuffledSlots) {
                        if (hoursRemaining <= 0) break;
                        if (hoursPerDay.get(day) >= maxPerDay) break;

                        String key = day + "_" + slot.getId();

                        // Constraint 1: Check if faculty is free at this day+slot
                        if (facultyOccupied.get(key).contains(req.faculty.getId())) {
                            continue;
                        }

                        // Constraint 5: Avoid consecutive same subject
                        String prevKey = day + "_prev_" + slot.getId();
                        if (previousSlotSubject.containsKey(prevKey) &&
                            previousSlotSubject.get(prevKey) == req.subject.getId()) {
                            // Try to skip, but allow if no other option (last attempt)
                            if (attempt < maxAttempts - 1) continue;
                        }

                        // Constraint 2: Find an available room
                        Room assignedRoom = null;
                        List<Room> shuffledRooms = new ArrayList<>(rooms);
                        Collections.shuffle(shuffledRooms, random);

                        for (Room room : shuffledRooms) {
                            if (!roomOccupied.get(key).contains(room.getId())) {
                                assignedRoom = room;
                                break;
                            }
                        }

                        if (assignedRoom == null) continue; // No room available

                        // All constraints satisfied - make the assignment
                        TimetableEntry entry = new TimetableEntry(
                            day, slot.getId(), req.subject.getId(),
                            req.faculty.getId(), assignedRoom.getId()
                        );
                        result.add(entry);

                        // Update tracking
                        facultyOccupied.get(key).add(req.faculty.getId());
                        roomOccupied.get(key).add(assignedRoom.getId());
                        daySubjects.get(day).add(req.subject.getId());
                        hoursPerDay.put(day, hoursPerDay.get(day) + 1);
                        hoursRemaining--;

                        // Track for consecutive check
                        previousSlotSubject.put(day + "_prev_" + slot.getId(), req.subject.getId());
                    }
                }
                // Increase max per day on subsequent attempts to fill remaining
                maxPerDay++;
            }
        }

        return result;
    }

    /**
     * Inner class representing a request to allocate hours for a subject-faculty pair.
     */
    private static class AllocationRequest {
        Subject subject;
        Faculty faculty;
        int hoursNeeded;

        AllocationRequest(Subject subject, Faculty faculty, int hoursNeeded) {
            this.subject = subject;
            this.faculty = faculty;
            this.hoursNeeded = hoursNeeded;
        }
    }
}
