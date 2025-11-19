package qn6;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String studentId = "27570";
        System.out.print("Employee ID (>=1000): ");
        int empId = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Full name: ");
        String name = sc.nextLine().trim();
        System.out.print("Position: ");
        String pos = sc.nextLine().trim();
        System.out.print("Base salary: ");
        double base = Double.parseDouble(sc.nextLine().trim());
        System.out.print("RSSB registered (true/false): ");
        boolean rssb = Boolean.parseBoolean(sc.nextLine().trim());
        Employee emp = new Employee(1, LocalDate.now(), LocalDate.now(), empId, name, pos, base, rssb);
        System.out.print("Month (1-12): ");
        int month = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Year (>=2000): ");
        int year = Integer.parseInt(sc.nextLine().trim());
        PayrollPeriod period = new PayrollPeriod(1, LocalDate.now(), LocalDate.now(), month, year, LocalDate.now(), LocalDate.now());
        System.out.print("Basic pay: ");
        double basicPay = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Transport allowance: ");
        double transport = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Housing allowance: ");
        double housing = Double.parseDouble(sc.nextLine().trim());
        SalaryStructure ss = new SalaryStructure(1, LocalDate.now(), LocalDate.now(), basicPay, transport, housing);
        System.out.print("Overtime hours: ");
        double oh = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Overtime rate: ");
        double orate = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Bonus: ");
        double bonus = Double.parseDouble(sc.nextLine().trim());
        Allowance al = new Allowance(1, LocalDate.now(), LocalDate.now(), oh, orate, bonus);
        System.out.print("Loan deduction: ");
        double loan = Double.parseDouble(sc.nextLine().trim());
        Deduction ded = new Deduction(1, LocalDate.now(), LocalDate.now(), 0, 0, loan);
        Payroll payroll = new Payroll(1, LocalDate.now(), LocalDate.now(), emp, period, ss, al, ded);
        Payslip payslip = new Payslip(1, LocalDate.now(), LocalDate.now(), payroll, "PSL-" + System.currentTimeMillis(), LocalDate.now());
        System.out.println(payslip.generatePayslip(studentId));
        sc.close();
    }
}
