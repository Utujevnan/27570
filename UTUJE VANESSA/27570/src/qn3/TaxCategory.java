package qn3;

public class TaxCategory extends Entity {
    private String categoryName;
    private double rate;
    private String code;

    public TaxCategory(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String categoryName, double rate, String code) {
        super(id, createdDate, updatedDate);
        if (categoryName == null || categoryName.isEmpty()) throw new IllegalArgumentException("categoryName required");
        if (rate <= 0) throw new IllegalArgumentException("rate must be > 0");
        if (code == null || code.length() < 3) throw new IllegalArgumentException("code must be >=3 chars");
        this.categoryName = categoryName;
        this.rate = rate;
        this.code = code;
    }

    public String getCategoryName() { return categoryName; }

    public double getRate() { return rate; }

    public String getCode() { return code; }
}
