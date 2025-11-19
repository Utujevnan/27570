package qn6;

import java.time.LocalDate;

public class Payslip extends Entity {
    private Payroll payroll;
    private String payslipNumber;
    private LocalDate issueDate;

    public Payslip(int id, LocalDate createdDate, LocalDate updatedDate, Payroll payroll, String payslipNumber, LocalDate issueDate) {
        super(id, createdDate, updatedDate);
        if (payroll == null) throw new IllegalArgumentException("payroll required");
        if (payslipNumber == null || payslipNumber.isEmpty()) throw new IllegalArgumentException("payslipNumber required");
        if (issueDate == null) throw new IllegalArgumentException("issueDate required");
        this.payroll = payroll;
        this.payslipNumber = payslipNumber;
        this.issueDate = issueDate;
    }

    public String generatePayslip(String studentId) {
        payroll.compute();
        StringBuilder sb = new StringBuilder();
        sb.append("StudentID:").append(studentId).append("\n");
        sb.append("Payslip No:").append(payslipNumber).append("\n");
        sb.append("Issue Date:").append(issueDate).append("\n");
        sb.append("Employee ID:").append(payroll.getEmployee().getEmployeeID()).append("\n");
        sb.append("Employee Name:").append(payroll.getEmployee().getFullName()).append("\n");
        sb.append("Position:").append(payroll.getEmployee().getPosition()).append("\n");
        sb.append("RSSB Registered:").append(payroll.getEmployee().isRssbRegistered()).append("\n");
        sb.append("Period:").append(payroll.getPeriod().getMonth()).append("/").append(payroll.getPeriod().getYear()).append("\n");
        sb.append("Basic Pay:").append(String.format("%.2f", payroll.getSalaryStructure().getBasicPay())).append("\n");
        sb.append("Transport Allowance:").append(String.format("%.2f", payroll.getSalaryStructure().getTransportAllowance())).append("\n");
        sb.append("Housing Allowance:").append(String.format("%.2f", payroll.getSalaryStructure().getHousingAllowance())).append("\n");
        sb.append("Overtime Hours:").append(String.format("%.2f", payroll.getAllowance().getOvertimeHours())).append("\n");
        sb.append("Overtime Rate:").append(String.format("%.2f", payroll.getAllowance().getOvertimeRate())).append("\n");
        sb.append("Overtime Amount:").append(String.format("%.2f", payroll.getAllowance().overtimeAmount())).append("\n");
        sb.append("Bonus:").append(String.format("%.2f", payroll.getAllowance().getBonus())).append("\n");
        sb.append("Gross Salary:").append(String.format("%.2f", payroll.getGrossSalary())).append("\n");
        sb.append("RSSB Contribution:").append(String.format("%.2f", payroll.getDeduction().getRssbContribution())).append("\n");
        sb.append("PAYE Tax:").append(String.format("%.2f", payroll.getDeduction().getPayeTax())).append("\n");
        sb.append("Loan Deduction:").append(String.format("%.2f", payroll.getDeduction().getLoanDeduction())).append("\n");
        sb.append("Total Deductions:").append(String.format("%.2f", payroll.getTotalDeductions())).append("\n");
        sb.append("Net Salary:").append(String.format("%.2f", payroll.getNetSalary())).append("\n");
        return sb.toString();
    }
}
