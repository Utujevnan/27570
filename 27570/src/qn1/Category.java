package qn1;

import java.time.LocalDate;

public class Category extends Entity {
    private String categoryName;
    private String categoryCode;

    public Category(int id, LocalDate createdDate, LocalDate updatedDate, String categoryName, String categoryCode) {
        super(id, createdDate, updatedDate);
        if (categoryName == null || categoryName.isEmpty()) throw new IllegalArgumentException("categoryName required");
        if (categoryCode == null || categoryCode.length() < 3 || !categoryCode.matches("[A-Za-z0-9]+")) throw new IllegalArgumentException("invalid categoryCode");
        this.categoryName = categoryName;
        this.categoryCode = categoryCode;
    }

    public String getCategoryName() { return categoryName; }

    public String getCategoryCode() { return categoryCode; }
}
