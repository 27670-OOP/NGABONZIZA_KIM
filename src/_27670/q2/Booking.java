package _27670.q2;

import java.util.Date;

public class Booking extends Passenger {
    private final Date bookingDate;
    private final String seatNumber;
    private final String travelClass;

    public Booking(int id, Date createdDate, Date updatedDate,
                   String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail,
                   String flightNumber, String departure, String destination, double baseFare,
                   String pilotName, String licenseNumber, int experienceYears,
                   String crewName, String role, String shift,
                   String passengerName, int age, String gender, String contact,
                   Date bookingDate, String seatNumber, String travelClass) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender, contact);
        requireNotNull(bookingDate, "bookingDate");
        requireNonBlank(seatNumber, "seatNumber");
        if (!"Economy".equalsIgnoreCase(travelClass) &&
                !"Business".equalsIgnoreCase(travelClass) &&
                !"First".equalsIgnoreCase(travelClass)) {
            throw new IllegalArgumentException("travelClass must be Economy, Business, or First");
        }
        this.bookingDate = bookingDate;
        this.seatNumber = seatNumber;
        this.travelClass = travelClass;
    }

    public Date getBookingDate() {
        return bookingDate;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public String getTravelClass() {
        return travelClass;
    }

    @Override
    public String toString() {
        return super.toString() + " -> Booking{" +
                "bookingDate=" + bookingDate +
                ", seatNumber='" + seatNumber + '\'' +
                ", travelClass='" + travelClass + '\'' +
                '}';
    }
}


