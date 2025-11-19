package _27670.q2;

import java.util.Date;

public class Airport extends Entity {
    private final String airportName;
    private final String code;
    private final String location;

    public Airport(int id, Date createdDate, Date updatedDate,
                   String airportName, String code, String location) {
        super(id, createdDate, updatedDate);
        requireNonBlank(airportName, "airportName");
        requireMatches(code, "[A-Z]{3}", "Airport code must be 3 uppercase letters");
        requireNonBlank(location, "location");
        this.airportName = airportName;
        this.code = code;
        this.location = location;
    }

    public String getAirportName() {
        return airportName;
    }

    public String getCode() {
        return code;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public String toString() {
        return super.toString() + " -> Airport{" +
                "airportName='" + airportName + '\'' +
                ", code='" + code + '\'' +
                ", location='" + location + '\'' +
                '}';
    }
}


