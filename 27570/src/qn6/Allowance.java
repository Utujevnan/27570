package qn6;

public class Allowance extends Entity {
    private double overtimeHours;
    private double overtimeRate;
    private double bonus;

    public Allowance(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, double overtimeHours, double overtimeRate, double bonus) {
        super(id, createdDate, updatedDate);
        if (overtimeHours < 0 || overtimeRate < 0 || bonus < 0) throw new IllegalArgumentException("allowance values must be >= 0");
        this.overtimeHours = overtimeHours;
        this.overtimeRate = overtimeRate;
        this.bonus = bonus;
    }

    public double getOvertimeHours() { return overtimeHours; }

    public double getOvertimeRate() { return overtimeRate; }

    public double getBonus() { return bonus; }

    public double overtimeAmount() { return overtimeHours * overtimeRate; }
}
