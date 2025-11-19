package _27670.q3;

import java.util.Date;

public class Employer extends Taxpayer {
    private final String employerName;
    private final String employerTIN;
    private final String contact;

    public Employer(int id, Date createdDate, Date updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address,
                    String employerName, String employerTIN, String contact) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code,
                tin, taxpayerName, address);
        validateNonBlank(employerName, "employerName");
        validatePattern(employerTIN, "\\d{9}", "employerTIN must be 9 digits");
        validatePattern(contact, "\\d{10}", "contact must be 10 digits");
        this.employerName = employerName;
        this.employerTIN = employerTIN;
        this.contact = contact;
    }

    public String getEmployerName() {
        return employerName;
    }

    public String getEmployerTIN() {
        return employerTIN;
    }

    public String getContact() {
        return contact;
    }

    @Override
    public String toString() {
        return super.toString() + " -> Employer{" +
                "employerName='" + employerName + '\'' +
                ", employerTIN='" + employerTIN + '\'' +
                ", contact='" + contact + '\'' +
                '}';
    }
}


