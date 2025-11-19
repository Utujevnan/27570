package qn4;

public class Organization extends Entity {
    private String orgName;
    private String address;
    private String contactEmail;

    public Organization(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String orgName, String address, String contactEmail) {
        super(id, createdDate, updatedDate);
        if (orgName == null || orgName.isEmpty()) throw new IllegalArgumentException("orgName required");
        if (address == null || address.isEmpty()) throw new IllegalArgumentException("address required");
        if (contactEmail == null || !contactEmail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) throw new IllegalArgumentException("invalid email");
        this.orgName = orgName;
        this.address = address;
        this.contactEmail = contactEmail;
    }

    public String getOrgName() { return orgName; }

    public String getAddress() { return address; }

    public String getContactEmail() { return contactEmail; }
}
