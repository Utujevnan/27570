package qn4;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProcurementReport extends Entity {
    private LocalDate reportDate;
    private String summary;
    private List<Invoice> invoices = new ArrayList<>();

    public ProcurementReport(int id, LocalDate createdDate, LocalDate updatedDate, LocalDate reportDate, String summary) {
        super(id, createdDate, updatedDate);
        if (reportDate == null) throw new IllegalArgumentException("reportDate required");
        this.reportDate = reportDate;
        this.summary = summary == null ? "" : summary;
    }

    public void addInvoice(Invoice inv) { if (inv == null) throw new IllegalArgumentException("inv required"); invoices.add(inv); }

    public double calculateTotal() { double t = 0; for (Invoice i : invoices) t += i.getInvoiceAmount(); return t; }

    public String generateReport(String studentId) {
        StringBuilder sb = new StringBuilder();
        sb.append("StudentID:").append(studentId).append("\n");
        sb.append("Report Date:").append(reportDate).append("\n");
        sb.append("Total Invoices:").append(invoices.size()).append("\n");
        sb.append("Total Amount:").append(String.format("%.2f", calculateTotal())).append("\n");
        sb.append("Summary:").append(summary).append("\n");
        return sb.toString();
    }
}
