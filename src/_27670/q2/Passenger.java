package _27670.q2;

import java.util.Date;

public class Passenger extends CabinCrew {
    private final String passengerName;
    private final int age;
    private final String gender;
    private final String contact;

    public Passenger(int id, Date createdDate, Date updatedDate,
                     String airportName, String code, String location,
                     String airlineName, String airlineCode, String contactEmail,
                     String flightNumber, String departure, String destination, double baseFare,
                     String pilotName, String licenseNumber, int experienceYears,
                     String crewName, String role, String shift,
                     String passengerName, int age, String gender, String contact) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift);
        requireNonBlank(passengerName, "passengerName");
        if (age <= 0) {
            throw new IllegalArgumentException("age must be > 0");
        }
        if (!"Male".equalsIgnoreCase(gender) &&
                !"Female".equalsIgnoreCase(gender) &&
                !"Other".equalsIgnoreCase(gender)) {
            throw new IllegalArgumentException("gender must be Male, Female, or Other");
        }
        requireNonBlank(contact, "contact");
        this.passengerName = passengerName;
        this.age = age;
        this.gender = gender;
        this.contact = contact;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getContact() {
        return contact;
    }

    @Override
    public String toString() {
        return super.toString() + " -> Passenger{" +
                "passengerName='" + passengerName + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", contact='" + contact + '\'' +
                '}';
    }
}


