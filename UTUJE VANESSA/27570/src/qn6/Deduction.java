package qn6;

public class Deduction extends Entity {
    private double rssbContribution;
    private double payeTax;
    private double loanDeduction;

    public Deduction(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, double rssbContribution, double payeTax, double loanDeduction) {
        super(id, createdDate, updatedDate);
        if (rssbContribution < 0 || payeTax < 0 || loanDeduction < 0) throw new IllegalArgumentException("deductions must be >= 0");
        this.rssbContribution = rssbContribution;
        this.payeTax = payeTax;
        this.loanDeduction = loanDeduction;
    }

    public double getRssbContribution() { return rssbContribution; }

    public double getPayeTax() { return payeTax; }

    public double getLoanDeduction() { return loanDeduction; }
}
