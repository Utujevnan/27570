package qn2;

import java.time.LocalDate;

public class Booking extends Entity {
    private LocalDate bookingDate;
    private String seatNumber;
    private String travelClass;
    private Flight flight;
    private Passenger passenger;

    public Booking(int id, LocalDate createdDate, LocalDate updatedDate, LocalDate bookingDate, String seatNumber, String travelClass, Flight flight, Passenger passenger) {
        super(id, createdDate, updatedDate);
        if (bookingDate == null) throw new IllegalArgumentException("bookingDate required");
        if (seatNumber == null || seatNumber.isEmpty()) throw new IllegalArgumentException("seatNumber required");
        if (travelClass == null || !("Economy".equalsIgnoreCase(travelClass) || "Business".equalsIgnoreCase(travelClass) || "First".equalsIgnoreCase(travelClass))) throw new IllegalArgumentException("invalid travelClass");
        if (flight == null) throw new IllegalArgumentException("flight required");
        if (passenger == null) throw new IllegalArgumentException("passenger required");
        this.bookingDate = bookingDate;
        this.seatNumber = seatNumber;
        this.travelClass = travelClass;
        this.flight = flight;
        this.passenger = passenger;
    }

    public LocalDate getBookingDate() { return bookingDate; }

    public String getSeatNumber() { return seatNumber; }

    public String getTravelClass() { return travelClass; }

    public Flight getFlight() { return flight; }

    public Passenger getPassenger() { return passenger; }
}
