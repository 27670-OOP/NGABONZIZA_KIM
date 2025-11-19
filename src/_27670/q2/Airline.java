package _27670.q2;

import java.util.Date;

public class Airline extends Airport {
    private final String airlineName;
    private final String airlineCode;
    private final String contactEmail;

    public Airline(int id, Date createdDate, Date updatedDate,
                   String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail) {
        super(id, createdDate, updatedDate, airportName, code, location);
        requireNonBlank(airlineName, "airlineName");
        requireMatches(airlineCode, "[A-Za-z]{2,4}", "airlineCode must be 2-4 letters");
        requireMatches(contactEmail, "^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$", "contactEmail must be valid");
        this.airlineName = airlineName;
        this.airlineCode = airlineCode;
        this.contactEmail = contactEmail;
    }

    public String getAirlineName() {
        return airlineName;
    }

    public String getAirlineCode() {
        return airlineCode;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    @Override
    public String toString() {
        return super.toString() + " -> Airline{" +
                "airlineName='" + airlineName + '\'' +
                ", airlineCode='" + airlineCode + '\'' +
                ", contactEmail='" + contactEmail + '\'' +
                '}';
    }
}


