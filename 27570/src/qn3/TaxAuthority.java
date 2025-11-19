package qn3;

public class TaxAuthority extends Entity {
    private String authorityName;
    private String region;
    private String email;

    public TaxAuthority(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String authorityName, String region, String email) {
        super(id, createdDate, updatedDate);
        if (authorityName == null || authorityName.isEmpty()) throw new IllegalArgumentException("authorityName required");
        if (region == null || region.isEmpty()) throw new IllegalArgumentException("region required");
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) throw new IllegalArgumentException("invalid email");
        this.authorityName = authorityName;
        this.region = region;
        this.email = email;
    }

    public String getAuthorityName() { return authorityName; }

    public String getRegion() { return region; }

    public String getEmail() { return email; }
}
