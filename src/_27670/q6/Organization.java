package _27670.q6;

import java.util.Date;

public class Organization extends Entity {
    private final String orgName;
    private final String orgCode;
    private final String rssbNumber;
    private final String contactEmail;

    public Organization(int id, Date createdDate, Date updatedDate,
                        String orgName, String orgCode, String rssbNumber, String contactEmail) {
        super(id, createdDate, updatedDate);
        requireNonBlank(orgName, "orgName");
        requirePattern(orgCode, ".{3,}", "orgCode must have at least 3 characters");
        requirePattern(rssbNumber, "\\d{8}", "rssbNumber must be 8 digits");
        requirePattern(contactEmail, "^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$", "contactEmail must be valid");
        this.orgName = orgName;
        this.orgCode = orgCode;
        this.rssbNumber = rssbNumber;
        this.contactEmail = contactEmail;
    }

    public String getOrgName() {
        return orgName;
    }

    public String getOrgCode() {
        return orgCode;
    }

    public String getRssbNumber() {
        return rssbNumber;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    @Override
    public String toString() {
        return super.toString() + " -> Organization{" +
                "orgName='" + orgName + '\'' +
                ", orgCode='" + orgCode + '\'' +
                ", rssbNumber='" + rssbNumber + '\'' +
                ", contactEmail='" + contactEmail + '\'' +
                '}';
    }
}


