package qn1;

import java.time.LocalDate;

public class TestCategory {
    public static void main(String[] args) {
        Category c = new Category(
                1,
                LocalDate.now(),
                LocalDate.now(),
                "Food",
                "FD1"
        );

        System.out.println("Category Name: " + c.getCategoryName());
        System.out.println("Category Code: " + c.getCategoryCode());
    }
}
