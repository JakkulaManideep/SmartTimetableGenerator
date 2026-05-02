package com.smarttimetable.controller;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import com.smarttimetable.dao.FacultyDAO;
import com.smarttimetable.dao.TimeSlotDAO;
import com.smarttimetable.dao.TimetableDAO;
import com.smarttimetable.model.Faculty;
import com.smarttimetable.model.TimeSlot;
import com.smarttimetable.model.TimetableEntry;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet for exporting the timetable as a PDF document.
 * Uses iText library to generate a formatted PDF with the timetable grid.
 */
public class ExportPDFServlet extends HttpServlet {

    private static final String[] DAYS = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};

    // Color palette for cells (pastel tones)
    private static final BaseColor[] CELL_COLORS = {
        new BaseColor(232, 245, 233),  // Light green
        new BaseColor(227, 242, 253),  // Light blue
        new BaseColor(255, 243, 224),  // Light orange
        new BaseColor(243, 229, 245),  // Light purple
        new BaseColor(255, 235, 238),  // Light pink
        new BaseColor(224, 247, 250),  // Light cyan
        new BaseColor(255, 249, 196),  // Light yellow
        new BaseColor(225, 245, 254),  // Light sky
    };

    private TimetableDAO timetableDAO;
    private TimeSlotDAO timeSlotDAO;
    private FacultyDAO facultyDAO;

    @Override
    public void init() throws ServletException {
        timetableDAO = new TimetableDAO();
        timeSlotDAO = new TimeSlotDAO();
        facultyDAO = new FacultyDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Check for faculty filter
        String facultyIdStr = request.getParameter("facultyId");
        List<TimetableEntry> entries;
        String title = "Weekly Timetable";

        if (facultyIdStr != null && !facultyIdStr.trim().isEmpty() && !"all".equals(facultyIdStr)) {
            try {
                int facultyId = Integer.parseInt(facultyIdStr);
                entries = timetableDAO.getByFacultyId(facultyId);
                Faculty fac = facultyDAO.getById(facultyId);
                if (fac != null) {
                    title = "Timetable - " + fac.getFacultyName();
                }
            } catch (NumberFormatException e) {
                entries = timetableDAO.getAll();
            }
        } else {
            entries = timetableDAO.getAll();
        }

        List<TimeSlot> slots = timeSlotDAO.getAll();

        // Set response headers for PDF download
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=\"timetable.pdf\"");

        try {
            // Create PDF document in landscape
            Document document = new Document(PageSize.A4.rotate(), 20, 20, 30, 30);
            PdfWriter.getInstance(document, response.getOutputStream());
            document.open();

            // Title
            Font titleFont = new Font(Font.FontFamily.HELVETICA, 20, Font.BOLD, new BaseColor(26, 35, 126));
            Paragraph titleParagraph = new Paragraph(title, titleFont);
            titleParagraph.setAlignment(Element.ALIGN_CENTER);
            titleParagraph.setSpacingAfter(20);
            document.add(titleParagraph);

            // Subtitle
            Font subtitleFont = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL, BaseColor.GRAY);
            Paragraph subtitle = new Paragraph("Smart Timetable Generator | Generated Automatically", subtitleFont);
            subtitle.setAlignment(Element.ALIGN_CENTER);
            subtitle.setSpacingAfter(15);
            document.add(subtitle);

            // Create table with columns: Time Slot + one per day
            PdfPTable table = new PdfPTable(DAYS.length + 1);
            table.setWidthPercentage(100);

            // Set column widths (time slot column slightly wider)
            float[] widths = new float[DAYS.length + 1];
            widths[0] = 1.5f;
            for (int i = 1; i <= DAYS.length; i++) widths[i] = 1f;
            table.setWidths(widths);

            // Header row
            Font headerFont = new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD, BaseColor.WHITE);
            BaseColor headerBg = new BaseColor(26, 35, 126);

            PdfPCell timeHeader = new PdfPCell(new Phrase("Time Slot", headerFont));
            timeHeader.setBackgroundColor(headerBg);
            timeHeader.setHorizontalAlignment(Element.ALIGN_CENTER);
            timeHeader.setVerticalAlignment(Element.ALIGN_MIDDLE);
            timeHeader.setPadding(8);
            table.addCell(timeHeader);

            for (String day : DAYS) {
                PdfPCell dayHeader = new PdfPCell(new Phrase(day, headerFont));
                dayHeader.setBackgroundColor(headerBg);
                dayHeader.setHorizontalAlignment(Element.ALIGN_CENTER);
                dayHeader.setVerticalAlignment(Element.ALIGN_MIDDLE);
                dayHeader.setPadding(8);
                table.addCell(dayHeader);
            }

            // Data rows
            Font cellFont = new Font(Font.FontFamily.HELVETICA, 8, Font.NORMAL);
            Font cellBoldFont = new Font(Font.FontFamily.HELVETICA, 8, Font.BOLD);

            for (TimeSlot slot : slots) {
                // Time slot cell
                PdfPCell slotCell = new PdfPCell(new Phrase(slot.getDisplayTime(), cellBoldFont));
                slotCell.setBackgroundColor(new BaseColor(232, 234, 246));
                slotCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                slotCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
                slotCell.setPadding(6);
                table.addCell(slotCell);

                // Day cells
                for (String day : DAYS) {
                    TimetableEntry match = null;
                    for (TimetableEntry entry : entries) {
                        if (entry.getDayName().equals(day) && entry.getSlotId() == slot.getId()) {
                            match = entry;
                            break;
                        }
                    }

                    if (match != null) {
                        // Build cell content
                        Phrase content = new Phrase();
                        content.add(new Chunk(match.getSubjectName() + "\n", cellBoldFont));
                        content.add(new Chunk(match.getFacultyName() + "\n", cellFont));
                        content.add(new Chunk(match.getRoomName(), cellFont));

                        PdfPCell dataCell = new PdfPCell(content);
                        BaseColor cellColor = CELL_COLORS[match.getSubjectId() % CELL_COLORS.length];
                        dataCell.setBackgroundColor(cellColor);
                        dataCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                        dataCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
                        dataCell.setPadding(5);
                        table.addCell(dataCell);
                    } else {
                        PdfPCell emptyCell = new PdfPCell(new Phrase("-", cellFont));
                        emptyCell.setBackgroundColor(new BaseColor(250, 250, 250));
                        emptyCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                        emptyCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
                        emptyCell.setPadding(5);
                        table.addCell(emptyCell);
                    }
                }
            }

            document.add(table);

            // Footer
            Paragraph footer = new Paragraph(
                "\nNote: This timetable was automatically generated. Please verify for any manual adjustments.",
                new Font(Font.FontFamily.HELVETICA, 8, Font.ITALIC, BaseColor.GRAY)
            );
            footer.setAlignment(Element.ALIGN_CENTER);
            document.add(footer);

            document.close();
        } catch (DocumentException e) {
            System.err.println("[ExportPDF] Error generating PDF: " + e.getMessage());
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error generating PDF");
        }
    }
}
