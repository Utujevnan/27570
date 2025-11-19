package qn2;

public class Airline extends Entity {
    private String airlineName;
    private String airlineCode;
    private String contactEmail;

    public Airline(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String airlineName, String airlineCode, String contactEmail) {
        super(id, createdDate, updatedDate);
        if (airlineName == null || airlineName.isEmpty()) throw new IllegalArgumentException("airlineName required");
        if (airlineCode == null || airlineCode.length() < 2 || airlineCode.length() > 4) throw new IllegalArgumentException("airlineCode 2-4 chars");
        if (contactEmail == null || !contactEmail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) throw new IllegalArgumentException("invalid email");
        this.airlineName = airlineName;
        this.airlineCode = airlineCode;
        this.contactEmail = contactEmail;
    }

    public String getAirlineName() { return airlineName; }

    public String getAirlineCode() { return airlineCode; }

    public String getContactEmail() { return contactEmail; }
}
