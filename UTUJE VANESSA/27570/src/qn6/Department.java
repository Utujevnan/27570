package qn6;

public class Department extends Entity {
    private String deptName;
    private String deptCode;
    private String managerName;

    public Department(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String deptName, String deptCode, String managerName) {
        super(id, createdDate, updatedDate);
        if (deptName == null || deptName.isEmpty()) throw new IllegalArgumentException("deptName required");
        if (deptCode == null || deptCode.length() < 3) throw new IllegalArgumentException("deptCode must be >= 3 chars");
        if (managerName == null || managerName.isEmpty()) throw new IllegalArgumentException("managerName required");
        this.deptName = deptName;
        this.deptCode = deptCode;
        this.managerName = managerName;
    }

    public String getDeptName() { return deptName; }

    public String getDeptCode() { return deptCode; }

    public String getManagerName() { return managerName; }
}
