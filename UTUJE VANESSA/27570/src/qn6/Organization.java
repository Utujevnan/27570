package qn6;

public class Organization extends Entity {
    private String orgName;
    private String orgCode;
    private String rssbNumber;
    private String contactEmail;

    public Organization(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail) {
        super(id, createdDate, updatedDate);
        if (orgName == null || orgName.isEmpty()) throw new IllegalArgumentException("orgName required");
        if (orgCode == null || orgCode.length() < 3) throw new IllegalArgumentException("orgCode must be >= 3 chars");
        if (rssbNumber == null || !rssbNumber.matches("\\d{8}")) throw new IllegalArgumentException("rssbNumber must be 8 digits");
        if (contactEmail == null || !contactEmail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) throw new IllegalArgumentException("invalid email");
        this.orgName = orgName;
        this.orgCode = orgCode;
        this.rssbNumber = rssbNumber;
        this.contactEmail = contactEmail;
    }

    public String getOrgName() { return orgName; }

    public String getOrgCode() { return orgCode; }

    public String getRssbNumber() { return rssbNumber; }

    public String getContactEmail() { return contactEmail; }
}
