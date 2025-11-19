package qn4;

public class Inspection extends Entity {
    private String inspectorName;
    private String status;
    private String remarks;

    public Inspection(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String inspectorName, String status, String remarks) {
        super(id, createdDate, updatedDate);
        if (inspectorName == null || inspectorName.isEmpty()) throw new IllegalArgumentException("inspectorName required");
        if (!"Passed".equalsIgnoreCase(status) && !"Failed".equalsIgnoreCase(status)) throw new IllegalArgumentException("status must be Passed/Failed");
        if (remarks == null) remarks = "";
        this.inspectorName = inspectorName;
        this.status = status;
        this.remarks = remarks;
    }

    public String getInspectorName() { return inspectorName; }

    public String getStatus() { return status; }

    public String getRemarks() { return remarks; }
}
