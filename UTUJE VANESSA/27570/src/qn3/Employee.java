package qn3;

public class Employee extends Entity {
    private String employeeName;
    private double salary;
    private String employeeTIN;

    public Employee(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String employeeName, double salary, String employeeTIN) {
        super(id, createdDate, updatedDate);
        if (employeeName == null || employeeName.isEmpty()) throw new IllegalArgumentException("employeeName required");
        if (salary <= 0) throw new IllegalArgumentException("salary must be > 0");
        if (employeeTIN == null || !employeeTIN.matches("\\d{9}")) throw new IllegalArgumentException("employeeTIN invalid");
        this.employeeName = employeeName;
        this.salary = salary;
        this.employeeTIN = employeeTIN;
    }

    public String getEmployeeName() { return employeeName; }

    public double getSalary() { return salary; }

    public String getEmployeeTIN() { return employeeTIN; }
}
