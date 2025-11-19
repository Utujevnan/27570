package qn6;

import java.time.LocalDate;

public class PayrollPeriod extends Entity {
    private int month;
    private int year;
    private LocalDate startDate;
    private LocalDate endDate;

    public PayrollPeriod(int id, LocalDate createdDate, LocalDate updatedDate, int month, int year, LocalDate startDate, LocalDate endDate) {
        super(id, createdDate, updatedDate);
        if (month < 1 || month > 12) throw new IllegalArgumentException("month must be 1-12");
        if (year < 2000) throw new IllegalArgumentException("year must be >= 2000");
        if (startDate == null || endDate == null) throw new IllegalArgumentException("dates required");
        this.month = month;
        this.year = year;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public int getMonth() { return month; }

    public int getYear() { return year; }

    public LocalDate getStartDate() { return startDate; }

    public LocalDate getEndDate() { return endDate; }
}
