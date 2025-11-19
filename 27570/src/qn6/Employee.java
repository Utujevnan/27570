package qn6;

public class Employee extends Entity {
    private int employeeID;
    private String fullName;
    private String position;
    private double baseSalary;
    private boolean rssbRegistered;

    public Employee(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered) {
        super(id, createdDate, updatedDate);
        if (employeeID < 1000) throw new IllegalArgumentException("employeeID must be >= 1000");
        if (fullName == null || fullName.isEmpty()) throw new IllegalArgumentException("fullName required");
        if (position == null || position.isEmpty()) throw new IllegalArgumentException("position required");
        if (baseSalary <= 0) throw new IllegalArgumentException("baseSalary must be > 0");
        this.employeeID = employeeID;
        this.fullName = fullName;
        this.position = position;
        this.baseSalary = baseSalary;
        this.rssbRegistered = rssbRegistered;
    }

    public int getEmployeeID() { return employeeID; }

    public String getFullName() { return fullName; }

    public String getPosition() { return position; }

    public double getBaseSalary() { return baseSalary; }

    public boolean isRssbRegistered() { return rssbRegistered; }
}
