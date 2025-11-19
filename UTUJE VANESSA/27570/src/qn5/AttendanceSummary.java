package qn5;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AttendanceSummary extends Entity {
    private LocalDate reportDate;
    private int totalPresent;
    private int totalAbsent;
    private List<AttendanceRecord> records = new ArrayList<>();

    public AttendanceSummary(int id, LocalDate createdDate, LocalDate updatedDate, LocalDate reportDate) {
        super(id, createdDate, updatedDate);
        if (reportDate == null) throw new IllegalArgumentException("reportDate required");
        this.reportDate = reportDate;
    }

    public void addRecord(AttendanceRecord r) { if (r == null) throw new IllegalArgumentException("record required"); records.add(r); if ("Present".equalsIgnoreCase(r.getStatus())) totalPresent++; else totalAbsent++; }

    public int getTotalPresent() { return totalPresent; }

    public int getTotalAbsent() { return totalAbsent; }

    public String generateSummary(String studentId) {
        int totalSessions = totalPresent + totalAbsent;
        double percent = totalSessions == 0 ? 0 : (totalPresent * 100.0) / totalSessions;
        StringBuilder sb = new StringBuilder();
        sb.append("StudentID:").append(studentId).append("\n");
        sb.append("Report Date:").append(reportDate).append("\n");
        sb.append("Total Present:").append(totalPresent).append("\n");
        sb.append("Total Absent:").append(totalAbsent).append("\n");
        sb.append("Attendance %:").append(String.format("%.2f", percent)).append("\n");
        return sb.toString();
    }
}
