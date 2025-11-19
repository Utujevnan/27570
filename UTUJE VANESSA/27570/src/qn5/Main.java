package qn5;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student ID: ");
        String studentId = sc.nextLine().trim();
        System.out.print("How many sessions to record? ");
        int n = Integer.parseInt(sc.nextLine().trim());
        AttendanceSummary summary = new AttendanceSummary(1, LocalDate.now(), LocalDate.now(), LocalDate.now());
        for (int i = 0; i < n; i++) {
            System.out.print("Session topic: ");
            String topic = sc.nextLine().trim();
            ClassSession s = new ClassSession(i+1, LocalDate.now(), LocalDate.now(), LocalDate.now(), topic);
            System.out.print("Status for session (Present/Absent): ");
            String status = sc.nextLine().trim();
            AttendanceRecord r = new AttendanceRecord(i+1, LocalDate.now(), LocalDate.now(), studentId, i+1, status);
            summary.addRecord(r);
        }
        System.out.println(summary.generateSummary(studentId));
        sc.close();
    }
}
