package qn2;

public class Pilot extends Entity {
    private String pilotName;
    private String licenseNumber;
    private int experienceYears;

    public Pilot(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String pilotName, String licenseNumber, int experienceYears) {
        super(id, createdDate, updatedDate);
        if (pilotName == null || pilotName.isEmpty()) throw new IllegalArgumentException("pilotName required");
        if (licenseNumber == null || licenseNumber.isEmpty()) throw new IllegalArgumentException("licenseNumber required");
        if (experienceYears < 2) throw new IllegalArgumentException("experienceYears must be >= 2");
        this.pilotName = pilotName;
        this.licenseNumber = licenseNumber;
        this.experienceYears = experienceYears;
    }

    public String getPilotName() { return pilotName; }

    public String getLicenseNumber() { return licenseNumber; }

    public int getExperienceYears() { return experienceYears; }
}
