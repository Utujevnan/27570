package qn2;

public class Flight extends Entity {
    private String flightNumber;
    private String departure;
    private String destination;
    private double baseFare;

    public Flight(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String flightNumber, String departure, String destination, double baseFare) {
        super(id, createdDate, updatedDate);
        if (flightNumber == null || flightNumber.isEmpty()) throw new IllegalArgumentException("flightNumber required");
        if (departure == null || departure.isEmpty()) throw new IllegalArgumentException("departure required");
        if (destination == null || destination.isEmpty()) throw new IllegalArgumentException("destination required");
        if (baseFare <= 0) throw new IllegalArgumentException("baseFare must be > 0");
        this.flightNumber = flightNumber;
        this.departure = departure;
        this.destination = destination;
        this.baseFare = baseFare;
    }

    public String getFlightNumber() { return flightNumber; }

    public String getDeparture() { return departure; }

    public String getDestination() { return destination; }

    public double getBaseFare() { return baseFare; }
}
