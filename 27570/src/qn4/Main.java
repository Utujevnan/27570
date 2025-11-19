package qn4;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student ID: ");
        String studentId = sc.nextLine().trim();
        ProcurementReport report = new ProcurementReport(1, LocalDate.now(), LocalDate.now(), LocalDate.now(), "Procurement summary");
        System.out.print("How many invoices to add? ");
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            System.out.print("Invoice no: ");
            String ino = sc.nextLine().trim();
            System.out.print("Invoice amount: ");
            double amt = Double.parseDouble(sc.nextLine().trim());
            Invoice inv = new Invoice(i+1, LocalDate.now(), LocalDate.now(), ino, amt);
            report.addInvoice(inv);
        }
        System.out.println(report.generateReport(studentId));
        sc.close();
    }
}
