package qn3;

import java.time.LocalDate;

public class TaxDeclaration extends Entity {
    private String declarationMonth;
    private double totalIncome;

    public TaxDeclaration(int id, LocalDate createdDate, LocalDate updatedDate, String declarationMonth, double totalIncome) {
        super(id, createdDate, updatedDate);
        if (declarationMonth == null || declarationMonth.isEmpty()) throw new IllegalArgumentException("declarationMonth required");
        if (totalIncome < 0) throw new IllegalArgumentException("totalIncome must be >= 0");
        this.declarationMonth = declarationMonth;
        this.totalIncome = totalIncome;
    }

    public String getDeclarationMonth() { return declarationMonth; }

    public double getTotalIncome() { return totalIncome; }
}
