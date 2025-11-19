package _27670.q2;

import java.util.Date;

public final class Ticket extends Payment {
    private final String ticketNumber;
    private final Date issueDate;
    private static final double TAX_RATE = 0.18;
    private static final double DISCOUNT = 50.0;

    public Ticket(int id, Date createdDate, Date updatedDate,
                  String airportName, String code, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare,
                  String pilotName, String licenseNumber, int experienceYears,
                  String crewName, String role, String shift,
                  String passengerName, int age, String gender, String contact,
                  Date bookingDate, String seatNumber, String travelClass,
                  Date paymentDate, String paymentMethod, double amountPaid,
                  String ticketNumber, Date issueDate) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender, contact,
                bookingDate, seatNumber, travelClass,
                paymentDate, paymentMethod, amountPaid);
        requireNonBlank(ticketNumber, "ticketNumber");
        requireNotNull(issueDate, "issueDate");
        this.ticketNumber = ticketNumber;
        this.issueDate = issueDate;
    }

    public String getTicketNumber() {
        return ticketNumber;
    }

    public Date getIssueDate() {
        return issueDate;
    }

    public double calculateFare() {
        double taxes = getBaseFare() * TAX_RATE;
        return getBaseFare() + taxes - DISCOUNT;
    }

    @Override
    public String toString() {
        return super.toString() + " -> Ticket{" +
                "ticketNumber='" + ticketNumber + '\'' +
                ", issueDate=" + issueDate +
                '}';
    }
}


