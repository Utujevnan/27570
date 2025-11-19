package qn3;

import java.time.LocalDate;

public class Payment extends Entity {
    private LocalDate paymentDate;
    private double paymentAmount;

    public Payment(int id, LocalDate createdDate, LocalDate updatedDate, LocalDate paymentDate, double paymentAmount) {
        super(id, createdDate, updatedDate);
        if (paymentDate == null) throw new IllegalArgumentException("paymentDate required");
        if (paymentAmount <= 0) throw new IllegalArgumentException("paymentAmount must be > 0");
        this.paymentDate = paymentDate;
        this.paymentAmount = paymentAmount;
    }

    public LocalDate getPaymentDate() { return paymentDate; }

    public double getPaymentAmount() { return paymentAmount; }
}
