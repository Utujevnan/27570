package qn2;

import java.time.LocalDate;

public class Ticket extends Entity {
    private String ticketNumber;
    private LocalDate issueDate;
    private Booking booking;
    private Payment payment;

    public Ticket(int id, LocalDate createdDate, LocalDate updatedDate, String ticketNumber, LocalDate issueDate, Booking booking, Payment payment) {
        super(id, createdDate, updatedDate);
        if (ticketNumber == null || ticketNumber.isEmpty()) throw new IllegalArgumentException("ticketNumber required");
        if (issueDate == null) throw new IllegalArgumentException("issueDate required");
        if (booking == null) throw new IllegalArgumentException("booking required");
        if (payment == null) throw new IllegalArgumentException("payment required");
        this.ticketNumber = ticketNumber;
        this.issueDate = issueDate;
        this.booking = booking;
        this.payment = payment;
    }

    public double calculateFare() {
        double base = booking.getFlight().getBaseFare();
        double taxes = base * 0.15;
        double discount = 0;
        String cls = booking.getTravelClass();
        if ("Business".equalsIgnoreCase(cls)) discount = -base * 0.2;
        if ("First".equalsIgnoreCase(cls)) discount = -base * 0.35;
        return base + taxes + discount;
    }

    public String generateTicket(String studentId) {
        StringBuilder sb = new StringBuilder();
        sb.append("StudentID:").append(studentId).append("\n");
        sb.append("Ticket Number:").append(ticketNumber).append("\n");
        sb.append("Issue Date:").append(issueDate).append("\n");
        sb.append("Passenger:").append(booking.getPassenger().getPassengerName()).append("\n");
        sb.append("Flight:").append(booking.getFlight().getFlightNumber()).append("\n");
        sb.append("Seat:").append(booking.getSeatNumber()).append("\n");
        sb.append("Class:").append(booking.getTravelClass()).append("\n");
        sb.append("Fare:").append(String.format("%.2f", calculateFare())).append("\n");
        return sb.toString();
    }
}
