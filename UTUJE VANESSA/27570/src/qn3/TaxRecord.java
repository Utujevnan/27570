package qn3;

import java.time.LocalDate;

public class TaxRecord extends Entity {
    private Employee employee;
    private TaxCategory category;
    private double credits;
    private TaxAssessment assessment;

    public TaxRecord(int id, LocalDate createdDate, LocalDate updatedDate, Employee employee, TaxCategory category, double credits) throws TaxDataException {
        super(id, createdDate, updatedDate);
        if (employee == null) throw new TaxDataException("employee required");
        if (category == null) throw new TaxDataException("category required");
        if (credits < 0) throw new TaxDataException("credits must be >= 0");
        this.employee = employee;
        this.category = category;
        this.credits = credits;
        this.assessment = new TaxAssessment(1, LocalDate.now(), LocalDate.now(), LocalDate.now(), 0);
    }

    public double computeTax() {
        double tax = (employee.getSalary() * category.getRate()) - credits;
        if (tax < 0) tax = 0;
        assessment = new TaxAssessment(assessment.getId(), assessment.getCreatedDate(), LocalDate.now(), LocalDate.now(), tax);
        return tax;
    }

    public String generateRecord(String studentId) {
        StringBuilder sb = new StringBuilder();
        sb.append("StudentID:").append(studentId).append("\n");
        sb.append("Employee:").append(employee.getEmployeeName()).append("\n");
        sb.append("TIN:").append(employee.getEmployeeTIN()).append("\n");
        sb.append("Salary:").append(String.format("%.2f", employee.getSalary())).append("\n");
        sb.append("Rate:").append(String.format("%.4f", category.getRate())).append("\n");
        sb.append("Credits:").append(String.format("%.2f", credits)).append("\n");
        sb.append("Assessed Tax:").append(String.format("%.2f", assessment.getAssessedTax())).append("\n");
        return sb.toString();
    }
}
