package qn5;

import java.time.LocalDate;

public class LeaveRequest extends Entity {
    private LocalDate requestDate;
    private String reason;
    private boolean approved;

    public LeaveRequest(int id, LocalDate createdDate, LocalDate updatedDate, LocalDate requestDate, String reason, boolean approved) {
        super(id, createdDate, updatedDate);
        if (requestDate == null) throw new IllegalArgumentException("requestDate required");
        if (reason == null || reason.isEmpty()) throw new IllegalArgumentException("reason required");
        this.requestDate = requestDate;
        this.reason = reason;
        this.approved = approved;
    }

    public LocalDate getRequestDate() { return requestDate; }

    public String getReason() { return reason; }

    public boolean isApproved() { return approved; }
}
