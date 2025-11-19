package qn4;

import java.time.LocalDate;

public class Invoice extends Entity {
    private String invoiceNo;
    private double invoiceAmount;

    public Invoice(int id, LocalDate createdDate, LocalDate updatedDate, String invoiceNo, double invoiceAmount) {
        super(id, createdDate, updatedDate);
        if (invoiceNo == null || invoiceNo.isEmpty()) throw new IllegalArgumentException("invoiceNo required");
        if (invoiceAmount <= 0) throw new IllegalArgumentException("invoiceAmount must be > 0");
        this.invoiceNo = invoiceNo;
        this.invoiceAmount = invoiceAmount;
    }

    public String getInvoiceNo() { return invoiceNo; }

    public double getInvoiceAmount() { return invoiceAmount; }
}
