package qn1;

import java.time.LocalDate;

public class StockItem extends Product {
    private int quantityAvailable;
    private int reorderLevel;

    public StockItem(int id, LocalDate createdDate, LocalDate updatedDate, String productName, double unitPrice, int stockLimit, int quantityAvailable, int reorderLevel) {
        super(id, createdDate, updatedDate, productName, unitPrice, stockLimit);
        if (quantityAvailable < 0 || reorderLevel < 0) throw new IllegalArgumentException("quantities must be >= 0");
        this.quantityAvailable = quantityAvailable;
        this.reorderLevel = reorderLevel;
    }

    public int getQuantityAvailable() { return quantityAvailable; }

    public int getReorderLevel() { return reorderLevel; }

    public void increaseQuantity(int q) { if (q < 0) throw new IllegalArgumentException("q must be >=0"); quantityAvailable += q; }

    public void decreaseQuantity(int q) { if (q < 0 || q > quantityAvailable) throw new IllegalArgumentException("invalid q"); quantityAvailable -= q; }
}
