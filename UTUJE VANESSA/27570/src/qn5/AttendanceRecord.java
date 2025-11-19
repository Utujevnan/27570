package qn5;

public class AttendanceRecord extends Entity {
    private String studentID;
    private int sessionID;
    private String status;

    public AttendanceRecord(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String studentID, int sessionID, String status) {
        super(id, createdDate, updatedDate);
        if (studentID == null || studentID.isEmpty()) throw new IllegalArgumentException("studentID required");
        if (status == null || !("Present".equalsIgnoreCase(status) || "Absent".equalsIgnoreCase(status))) throw new IllegalArgumentException("status must be Present/Absent");
        this.studentID = studentID;
        this.sessionID = sessionID;
        this.status = status;
    }

    public String getStudentID() { return studentID; }

    public int getSessionID() { return sessionID; }

    public String getStatus() { return status; }
}
