package qn1;

import java.time.LocalDate;

public class StockReport extends Entity {
    private LocalDate reportDate;
    private String remarks;
    private Inventory inventory;

    public StockReport(int id, LocalDate createdDate, LocalDate updatedDate, LocalDate reportDate, String remarks, Inventory inventory) {
        super(id, createdDate, updatedDate);
        if (reportDate == null) throw new IllegalArgumentException("reportDate required");
        if (inventory == null) throw new IllegalArgumentException("inventory required");
        this.reportDate = reportDate;
        this.remarks = remarks == null ? "" : remarks;
        this.inventory = inventory;
    }

    public String generateReport(String studentId) {
        StringBuilder sb = new StringBuilder();
        sb.append("StudentID:").append(studentId).append("\n");
        sb.append("Report Date:").append(reportDate).append("\n");
        sb.append("Total Items:").append(inventory.totalItems()).append("\n");
        sb.append("Stock Value:").append(String.format("%.2f", inventory.stockValue())).append("\n");
        sb.append("Remarks:").append(remarks).append("\n");
        return sb.toString();
    }
}
