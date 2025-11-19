package _27670.q1;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class
StockManagementMain {
    private static final String STUDENT_ID = "27670";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);
        try {
            System.out.print("Enter product name: ");
            String productName = scanner.nextLine();

            System.out.print("Enter unit price: ");
            double unitPrice = Double.parseDouble(scanner.nextLine());

            System.out.print("Enter stock limit: ");
            int stockLimit = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter sale date (yyyy-MM-dd): ");
            Date saleDate = parseDate(scanner.nextLine(), sdf);

            System.out.print("Enter sold quantity: ");
            int soldQuantity = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter customer name: ");
            String customerName = scanner.nextLine();

            Date defaultDate = parseDate("2025-01-01", sdf);
            Date purchaseDate = parseDate("2025-01-02", sdf);
            Date reportDate = new Date();

            StockReport stockReport = new StockReport(
                    1, defaultDate, defaultDate,
                    "Central Warehouse", "Kigali", "0781234567",
                    "Electronics", "ELE123",
                    "Tech Supplier Ltd", "info@techsupplier.com", "0789876543",
                    productName, unitPrice, stockLimit,
                    120, 20,
                    purchaseDate, 80, "Tech Supplier Ltd",
                    saleDate, soldQuantity, customerName,
                    100, unitPrice * 100,
                    reportDate, "Sales captured: " + soldQuantity
            );

            System.out.println(STUDENT_ID + " " + stockReport);
            System.out.println(STUDENT_ID + " " + stockReport.generateReport());
        } catch (IllegalArgumentException | ParseException ex) {
            System.out.println(STUDENT_ID + " Error: " + ex.getMessage());
        } finally {
            scanner.close();
        }
    }

    private static Date parseDate(String value, SimpleDateFormat sdf) throws ParseException {
        return sdf.parse(value);
    }
}


