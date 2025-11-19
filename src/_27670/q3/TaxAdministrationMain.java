package _27670.q3;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class TaxAdministrationMain {
    private static final String STUDENT_ID = "27670";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);
        try {
            System.out.print("Enter employee name: ");
            String employeeName = scanner.nextLine();

            System.out.print("Enter employee salary: ");
            double salary = Double.parseDouble(scanner.nextLine());

            System.out.print("Enter payment amount: ");
            double paymentAmount = Double.parseDouble(scanner.nextLine());

            Date defaultDate = sdf.parse("2025-03-01");
            Date assessmentDate = new Date();
            Date paymentDate = new Date();

            TaxRecord record = new TaxRecord(
                    3, defaultDate, defaultDate,
                    "Rwanda Revenue Authority", "Kigali", "info@rra.gov.rw",
                    "PAYE", 0.2, "PAY123",
                    "123456789", "Prime Taxpayer", "Kigali",
                    "Future Tech Ltd", "987654321", "0784567890",
                    employeeName, salary, "456123789",
                    "March 2025", salary,
                    assessmentDate, salary * 0.2,
                    paymentDate, paymentAmount,
                    "RC" + System.currentTimeMillis(), paymentAmount
            );

            System.out.println(STUDENT_ID + " " + record);
            System.out.println(STUDENT_ID + " Computed Tax: " + record.computeTax());
        } catch (TaxDataException | ParseException ex) {
            System.out.println(STUDENT_ID + " Error: " + ex.getMessage());
        } finally {
            scanner.close();
        }
    }
}

