package qn1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Inventory extends Entity {
    private List<StockItem> items = new ArrayList<>();

    public Inventory(int id, LocalDate createdDate, LocalDate updatedDate) {
        super(id, createdDate, updatedDate);
    }

    public void addItem(StockItem item) { if (item == null) throw new IllegalArgumentException("item required"); items.add(item); }

    public List<StockItem> getItems() { return items; }

    public int totalItems() { int s = 0; for (StockItem it : items) s += it.getQuantityAvailable(); return s; }

    public double stockValue() { double v = 0; for (StockItem it : items) v += it.getQuantityAvailable() * it.getUnitPrice(); return v; }
}
