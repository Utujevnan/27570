package qn3;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student ID: ");
        String studentId = sc.nextLine().trim();
        System.out.print("Employee name: ");
        String en = sc.nextLine().trim();
        System.out.print("Employee TIN (9 digits): ");
        String tin = sc.nextLine().trim();
        System.out.print("Salary: ");
        double salary = Double.parseDouble(sc.nextLine().trim());
        try {
            Employee emp = new Employee(1, LocalDate.now(), LocalDate.now(), en, salary, tin);
            System.out.print("Tax category name: ");
            String cname = sc.nextLine().trim();
            System.out.print("Rate (as decimal, e.g. 0.18): ");
            double rate = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Category code: ");
            String code = sc.nextLine().trim();
            TaxCategory cat = new TaxCategory(1, LocalDate.now(), LocalDate.now(), cname, rate, code);
            System.out.print("Credits: ");
            double credits = Double.parseDouble(sc.nextLine().trim());
            TaxRecord rec = new TaxRecord(1, LocalDate.now(), LocalDate.now(), emp, cat, credits);
            double tax = rec.computeTax();
            System.out.println(rec.generateRecord(studentId));
        } catch (TaxDataException | IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
        sc.close();
    }
}
