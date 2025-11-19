package _27670.q5;

import java.util.Date;

public class Institution extends Entity {
    private final String institutionName;
    private final String code;
    private final String address;

    public Institution(int id, Date createdDate, Date updatedDate,
                       String institutionName, String code, String address) {
        super(id, createdDate, updatedDate);
        requireNonBlank(institutionName, "institutionName");
        requirePattern(code, ".{3,}", "code must have at least 3 characters");
        requireNonBlank(address, "address");
        this.institutionName = institutionName;
        this.code = code;
        this.address = address;
    }

    public String getInstitutionName() {
        return institutionName;
    }

    public String getCode() {
        return code;
    }

    public String getAddress() {
        return address;
    }

    @Override
    public String toString() {
        return super.toString() + " -> Institution{" +
                "institutionName='" + institutionName + '\'' +
                ", code='" + code + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}


