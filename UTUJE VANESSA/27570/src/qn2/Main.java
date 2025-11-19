package qn2;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student ID: ");
        String studentId = sc.nextLine().trim();
        System.out.print("Passenger name: ");
        String pname = sc.nextLine().trim();
        System.out.print("Age: ");
        int age = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Gender (Male/Female/Other): ");
        String gender = sc.nextLine().trim();
        Passenger p = new Passenger(1, LocalDate.now(), LocalDate.now(), pname, age, gender);
        System.out.print("Flight number: ");
        String fno = sc.nextLine().trim();
        System.out.print("Departure: ");
        String dep = sc.nextLine().trim();
        System.out.print("Destination: ");
        String dest = sc.nextLine().trim();
        System.out.print("Base fare: ");
        double base = Double.parseDouble(sc.nextLine().trim());
        Flight f = new Flight(1, LocalDate.now(), LocalDate.now(), fno, dep, dest, base);
        System.out.print("Seat number: ");
        String seat = sc.nextLine().trim();
        System.out.print("Travel class (Economy/Business/First): ");
        String tclass = sc.nextLine().trim();
        Booking b = new Booking(1, LocalDate.now(), LocalDate.now(), LocalDate.now(), seat, tclass, f, p);
        System.out.print("Payment method: ");
        String pm = sc.nextLine().trim();
        System.out.print("Amount paid: ");
        double amt = Double.parseDouble(sc.nextLine().trim());
        Payment pay = new Payment(1, LocalDate.now(), LocalDate.now(), LocalDate.now(), pm, amt);
        Ticket t = new Ticket(1, LocalDate.now(), LocalDate.now(), "TKT-" + System.currentTimeMillis(), LocalDate.now(), b, pay);
        System.out.println(t.generateTicket(studentId));
        sc.close();
    }
}
