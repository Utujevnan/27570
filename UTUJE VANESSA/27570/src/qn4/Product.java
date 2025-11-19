package qn4;

public class Product extends Entity {
    private String productName;
    private double unitPrice;
    private int quantity;

    public Product(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String productName, double unitPrice, int quantity) {
        super(id, createdDate, updatedDate);
        if (productName == null || productName.isEmpty()) throw new IllegalArgumentException("productName required");
        if (unitPrice <= 0) throw new IllegalArgumentException("unitPrice must be > 0");
        if (quantity < 0) throw new IllegalArgumentException("quantity must be >= 0");
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getProductName() { return productName; }

    public double getUnitPrice() { return unitPrice; }

    public int getQuantity() { return quantity; }
}
