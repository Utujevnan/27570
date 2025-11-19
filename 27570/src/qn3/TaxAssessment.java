package qn3;

import java.time.LocalDate;

public class TaxAssessment extends Entity {
    private LocalDate assessmentDate;
    private double assessedTax;

    public TaxAssessment(int id, LocalDate createdDate, LocalDate updatedDate, LocalDate assessmentDate, double assessedTax) {
        super(id, createdDate, updatedDate);
        if (assessmentDate == null) throw new IllegalArgumentException("assessmentDate required");
        if (assessedTax < 0) throw new IllegalArgumentException("assessedTax must be >= 0");
        this.assessmentDate = assessmentDate;
        this.assessedTax = assessedTax;
    }

    public LocalDate getAssessmentDate() { return assessmentDate; }

    public double getAssessedTax() { return assessedTax; }
}
