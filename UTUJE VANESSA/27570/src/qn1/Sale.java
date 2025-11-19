package qn1;

import java.time.LocalDate;

public class Sale extends Entity {
    private LocalDate saleDate;
    private int soldQuantity;
    private String customerName;

    public Sale(int id, LocalDate createdDate, LocalDate updatedDate, LocalDate saleDate, int soldQuantity, String customerName) {
        super(id, createdDate, updatedDate);
        if (saleDate == null) throw new IllegalArgumentException("saleDate required");
        if (soldQuantity <= 0) throw new IllegalArgumentException("soldQuantity must be > 0");
        if (customerName == null || customerName.isEmpty()) throw new IllegalArgumentException("customerName required");
        this.saleDate = saleDate;
        this.soldQuantity = soldQuantity;
        this.customerName = customerName;
    }

    public LocalDate getSaleDate() { return saleDate; }

    public int getSoldQuantity() { return soldQuantity; }

    public String getCustomerName() { return customerName; }
}
