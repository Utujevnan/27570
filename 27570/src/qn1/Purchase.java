package qn1;

import java.time.LocalDate;

public class Purchase extends Entity {
    private LocalDate purchaseDate;
    private int purchasedQuantity;
    private String supplierName;

    public Purchase(int id, LocalDate createdDate, LocalDate updatedDate, LocalDate purchaseDate, int purchasedQuantity, String supplierName) {
        super(id, createdDate, updatedDate);
        if (purchaseDate == null) throw new IllegalArgumentException("purchaseDate required");
        if (purchasedQuantity <= 0) throw new IllegalArgumentException("purchasedQuantity must be > 0");
        if (supplierName == null || supplierName.isEmpty()) throw new IllegalArgumentException("supplierName required");
        this.purchaseDate = purchaseDate;
        this.purchasedQuantity = purchasedQuantity;
        this.supplierName = supplierName;
    }

    public LocalDate getPurchaseDate() { return purchaseDate; }

    public int getPurchasedQuantity() { return purchasedQuantity; }

    public String getSupplierName() { return supplierName; }
}
