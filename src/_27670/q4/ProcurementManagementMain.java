package _27670.q4;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class ProcurementManagementMain {
    private static final String STUDENT_ID = "27670";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);
        try {
            System.out.print("Enter supplier name: ");
            String supplierName = scanner.nextLine();

            System.out.print("Enter product name: ");
            String productName = scanner.nextLine();

            System.out.print("Enter unit price: ");
            double unitPrice = Double.parseDouble(scanner.nextLine());

            System.out.print("Enter quantity: ");
            int quantity = Integer.parseInt(scanner.nextLine());

            Date baseDate = sdf.parse("2025-04-01");
            Date orderDate = new Date();

            ProcurementReport report = new ProcurementReport(
                    4, baseDate, baseDate,
                    "Global Supplies Ltd", "Kigali", "contact@globalsupplies.com",
                    "Procurement", "PRC01",
                    supplierName, "123456789", "0789999999",
                    productName, unitPrice, quantity,
                    "PO" + System.currentTimeMillis(), orderDate, unitPrice * quantity,
                    orderDate, "Fast Logistics",
                    "Inspector Jane", "Passed", "Items verified",
                    "INV0", unitPrice * quantity,
                    new Date(), "Monthly procurement summary"
            );

            Invoice[] sampleInvoices = new Invoice[]{
                    buildInvoice("INV101", unitPrice * quantity * 1.1, baseDate),
                    buildInvoice("INV102", unitPrice * quantity * 0.9, baseDate)
            };

            double total = report.calculateTotal(sampleInvoices);
            System.out.println(STUDENT_ID + " " + report);
            System.out.println(STUDENT_ID + " Total Invoice Amount: " + total);
        } catch (IllegalArgumentException | ParseException ex) {
            System.out.println(STUDENT_ID + " Error: " + ex.getMessage());
        } finally {
            scanner.close();
        }
    }

    private static Invoice buildInvoice(String invoiceNo, double amount, Date baseDate) {
        return new Invoice(
                40, baseDate, baseDate,
                "Global Supplies Ltd", "Kigali", "contact@globalsupplies.com",
                "Procurement", "PRC01",
                "Default Supplier", "123456789", "0789999999",
                "Default Product", 100, 5,
                invoiceNo.replace("INV", "PO"), baseDate, amount,
                baseDate, "Fast Logistics",
                "Inspector Jane", "Passed", "Auto-generated",
                invoiceNo, amount
        );
    }
}

