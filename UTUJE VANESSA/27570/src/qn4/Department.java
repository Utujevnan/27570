package qn4;

public class Department extends Entity {
    private String deptName;
    private String deptCode;

    public Department(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String deptName, String deptCode) {
        super(id, createdDate, updatedDate);
        if (deptName == null || deptName.isEmpty()) throw new IllegalArgumentException("deptName required");
        if (deptCode == null || deptCode.length() < 3 || !deptCode.matches("[A-Za-z0-9]+")) throw new IllegalArgumentException("invalid deptCode");
        this.deptName = deptName;
        this.deptCode = deptCode;
    }

    public String getDeptName() { return deptName; }

    public String getDeptCode() { return deptCode; }
}
