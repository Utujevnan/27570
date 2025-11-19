package qn2;

public class Airport extends Entity {
    private String airportName;
    private String code;
    private String location;

    public Airport(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String airportName, String code, String location) {
        super(id, createdDate, updatedDate);
        if (airportName == null || airportName.isEmpty()) throw new IllegalArgumentException("airportName required");
        if (code == null || !code.matches("[A-Z]{3}")) throw new IllegalArgumentException("code must be 3 uppercase letters");
        if (location == null || location.isEmpty()) throw new IllegalArgumentException("location required");
        this.airportName = airportName;
        this.code = code;
        this.location = location;
    }

    public String getAirportName() { return airportName; }

    public String getCode() { return code; }

    public String getLocation() { return location; }
}
