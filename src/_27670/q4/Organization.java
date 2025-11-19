package _27670.q4;

import java.util.Date;

public class Organization extends Entity {
    private final String orgName;
    private final String address;
    private final String contactEmail;

    public Organization(int id, Date createdDate, Date updatedDate,
                        String orgName, String address, String contactEmail) {
        super(id, createdDate, updatedDate);
        requireNonBlank(orgName, "orgName");
        requireNonBlank(address, "address");
        requirePattern(contactEmail, "^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$", "contactEmail must be valid");
        this.orgName = orgName;
        this.address = address;
        this.contactEmail = contactEmail;
    }

    public String getOrgName() {
        return orgName;
    }

    public String getAddress() {
        return address;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    @Override
    public String toString() {
        return super.toString() + " -> Organization{" +
                "orgName='" + orgName + '\'' +
                ", address='" + address + '\'' +
                ", contactEmail='" + contactEmail + '\'' +
                '}';
    }
}


