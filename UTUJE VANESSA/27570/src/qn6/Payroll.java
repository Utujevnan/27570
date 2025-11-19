package qn6;

public class Payroll extends Entity {
    private Employee employee;
    private PayrollPeriod period;
    private SalaryStructure salaryStructure;
    private Allowance allowance;
    private Deduction deduction;
    private double grossSalary;
    private double totalDeductions;
    private double netSalary;

    public Payroll(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, Employee employee, PayrollPeriod period, SalaryStructure salaryStructure, Allowance allowance, Deduction deduction) {
        super(id, createdDate, updatedDate);
        if (employee == null) throw new IllegalArgumentException("employee required");
        if (period == null) throw new IllegalArgumentException("period required");
        if (salaryStructure == null) throw new IllegalArgumentException("salaryStructure required");
        if (allowance == null) throw new IllegalArgumentException("allowance required");
        if (deduction == null) throw new IllegalArgumentException("deduction required");
        this.employee = employee;
        this.period = period;
        this.salaryStructure = salaryStructure;
        this.allowance = allowance;
        this.deduction = deduction;
    }

    public void compute() {
        grossSalary = salaryStructure.getBasicPay() + salaryStructure.getTransportAllowance() + salaryStructure.getHousingAllowance() + allowance.overtimeAmount() + allowance.getBonus();
        double rssb = salaryStructure.getBasicPay() * 0.05;
        double paye = grossSalary * 0.10;
        double loan = deduction.getLoanDeduction();
        totalDeductions = rssb + paye + loan;
        netSalary = grossSalary - totalDeductions;
        deduction = new Deduction(deduction.getId(), deduction.getCreatedDate(), deduction.getUpdatedDate(), rssb, paye, loan);
    }

    public double getGrossSalary() { return grossSalary; }

    public double getTotalDeductions() { return totalDeductions; }

    public double getNetSalary() { return netSalary; }

    public Employee getEmployee() { return employee; }

    public PayrollPeriod getPeriod() { return period; }

    public SalaryStructure getSalaryStructure() { return salaryStructure; }

    public Allowance getAllowance() { return allowance; }

    public Deduction getDeduction() { return deduction; }
}
