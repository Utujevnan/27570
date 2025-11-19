package qn1;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student ID: ");
        String studentId = sc.nextLine().trim();
        Inventory inv = new Inventory(1, LocalDate.now(), LocalDate.now());
        System.out.print("How many stock items to add? ");
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            System.out.print("Product name: ");
            String pname = sc.nextLine().trim();
            System.out.print("Unit price: ");
            double price = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Stock limit: ");
            int sl = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Quantity available: ");
            int qa = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Reorder level: ");
            int rl = Integer.parseInt(sc.nextLine().trim());
            StockItem it = new StockItem(i+1, LocalDate.now(), LocalDate.now(), pname, price, sl, qa, rl);
            inv.addItem(it);
        }
        StockReport rep = new StockReport(1, LocalDate.now(), LocalDate.now(), LocalDate.now(), "Generated report", inv);
        System.out.println(rep.generateReport(studentId));
        sc.close();
    }
}
