package _27670.q2;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class FlightBookingMain {
    private static final String STUDENT_ID = "27670";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);
        try {
            System.out.print("Enter flight number: ");
            String flightNumber = scanner.nextLine();

            System.out.print("Enter base fare: ");
            double baseFare = Double.parseDouble(scanner.nextLine());

            System.out.print("Enter passenger name: ");
            String passengerName = scanner.nextLine();

            System.out.print("Enter passenger age: ");
            int age = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter travel class (Economy/Business/First): ");
            String travelClass = scanner.nextLine();

            Date createdDate = sdf.parse("2025-02-01");
            Date bookingDate = new Date();
            Date paymentDate = new Date();
            Date issueDate = new Date();

            Ticket ticket = new Ticket(
                    2, createdDate, createdDate,
                    "Kigali International", "KGL", "Kigali",
                    "AeroLink", "AL", "support@aerolink.com",
                    flightNumber, "KGL", "NBO", baseFare,
                    "Captain Joe", "LIC1234", 10,
                    "Crew A", "Attendant", "Day",
                    passengerName, age, "Other", "0780000000",
                    bookingDate, "12A", travelClass,
                    paymentDate, "CARD", baseFare,
                    "TK" + System.currentTimeMillis(), issueDate
            );

            System.out.println(STUDENT_ID + " " + ticket);
            double fare = ticket.calculateFare();
            System.out.println(STUDENT_ID + " Final Fare: " + fare);
        } catch (IllegalArgumentException | ParseException ex) {
            System.out.println(STUDENT_ID + " Error: " + ex.getMessage());
        } finally {
            scanner.close();
        }
    }
}

