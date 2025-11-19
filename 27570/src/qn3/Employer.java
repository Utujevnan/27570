package qn3;

public class Employer extends Entity {
    private String employerName;
    private String employerTIN;
    private String contact;

    public Employer(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String employerName, String employerTIN, String contact) {
        super(id, createdDate, updatedDate);
        if (employerName == null || employerName.isEmpty()) throw new IllegalArgumentException("employerName required");
        if (employerTIN == null || !employerTIN.matches("\\d{9}")) throw new IllegalArgumentException("employerTIN must be 9 digits");
        if (contact == null || !contact.matches("\\d{10}")) throw new IllegalArgumentException("contact must be 10 digits");
        this.employerName = employerName;
        this.employerTIN = employerTIN;
        this.contact = contact;
    }

    public String getEmployerName() { return employerName; }

    public String getEmployerTIN() { return employerTIN; }

    public String getContact() { return contact; }
}
