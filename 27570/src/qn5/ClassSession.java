package qn5;

import java.time.LocalDate;

public class ClassSession extends Entity {
    private LocalDate sessionDate;
    private String topic;

    public ClassSession(int id, LocalDate createdDate, LocalDate updatedDate, LocalDate sessionDate, String topic) {
        super(id, createdDate, updatedDate);
        if (sessionDate == null) throw new IllegalArgumentException("sessionDate required");
        if (topic == null || topic.isEmpty()) throw new IllegalArgumentException("topic required");
        this.sessionDate = sessionDate;
        this.topic = topic;
    }

    public LocalDate getSessionDate() { return sessionDate; }

    public String getTopic() { return topic; }
}
