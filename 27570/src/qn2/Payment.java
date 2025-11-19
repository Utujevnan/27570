package qn2;

import java.time.LocalDate;

public class Payment extends Entity {
    private LocalDate paymentDate;
    private String paymentMethod;
    private double amountPaid;

    public Payment(int id, LocalDate createdDate, LocalDate updatedDate, LocalDate paymentDate, String paymentMethod, double amountPaid) {
        super(id, createdDate, updatedDate);
        if (paymentDate == null) throw new IllegalArgumentException("paymentDate required");
        if (paymentMethod == null || paymentMethod.isEmpty()) throw new IllegalArgumentException("paymentMethod required");
        if (amountPaid <= 0) throw new IllegalArgumentException("amountPaid must be > 0");
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
        this.amountPaid = amountPaid;
    }

    public LocalDate getPaymentDate() { return paymentDate; }

    public String getPaymentMethod() { return paymentMethod; }

    public double getAmountPaid() { return amountPaid; }
}
