package qn2;

public class CabinCrew extends Entity {
    private String crewName;
    private String role;
    private String shift;

    public CabinCrew(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String crewName, String role, String shift) {
        super(id, createdDate, updatedDate);
        if (crewName == null || crewName.isEmpty()) throw new IllegalArgumentException("crewName required");
        if (role == null || role.isEmpty()) throw new IllegalArgumentException("role required");
        if (!"Day".equals(shift) && !"Night".equals(shift)) throw new IllegalArgumentException("shift must be Day or Night");
        this.crewName = crewName;
        this.role = role;
        this.shift = shift;
    }

    public String getCrewName() { return crewName; }

    public String getRole() { return role; }

    public String getShift() { return shift; }
}
