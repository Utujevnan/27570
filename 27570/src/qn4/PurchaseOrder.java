package qn4;

import java.time.LocalDate;

public class PurchaseOrder extends Entity {
    private String poNumber;
    private LocalDate orderDate;
    private double totalAmount;

    public PurchaseOrder(int id, LocalDate createdDate, LocalDate updatedDate, String poNumber, LocalDate orderDate, double totalAmount) {
        super(id, createdDate, updatedDate);
        if (poNumber == null || poNumber.isEmpty()) throw new IllegalArgumentException("poNumber required");
        if (orderDate == null) throw new IllegalArgumentException("orderDate required");
        if (totalAmount <= 0) throw new IllegalArgumentException("totalAmount must be > 0");
        this.poNumber = poNumber;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
    }

    public String getPoNumber() { return poNumber; }

    public LocalDate getOrderDate() { return orderDate; }

    public double getTotalAmount() { return totalAmount; }
}
