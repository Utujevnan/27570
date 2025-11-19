package qn5;

public class Department extends Entity {
    private String departmentName;
    private String departmentHead;

    public Department(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String departmentName, String departmentHead) {
        super(id, createdDate, updatedDate);
        if (departmentName == null || departmentName.isEmpty()) throw new IllegalArgumentException("departmentName required");
        if (departmentHead == null || departmentHead.isEmpty()) throw new IllegalArgumentException("departmentHead required");
        this.departmentName = departmentName;
        this.departmentHead = departmentHead;
    }

    public String getDepartmentName() { return departmentName; }

    public String getDepartmentHead() { return departmentHead; }
}
