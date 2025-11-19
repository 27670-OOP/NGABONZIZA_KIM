package _27670.q3;

import java.util.Date;

public class TaxAuthority extends Entity {
    private final String authorityName;
    private final String region;
    private final String email;

    public TaxAuthority(int id, Date createdDate, Date updatedDate,
                        String authorityName, String region, String email) {
        super(id, createdDate, updatedDate);
        validateNonBlank(authorityName, "authorityName");
        validateNonBlank(region, "region");
        validatePattern(email, "^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$", "email must be valid");
        this.authorityName = authorityName;
        this.region = region;
        this.email = email;
    }

    public String getAuthorityName() {
        return authorityName;
    }

    public String getRegion() {
        return region;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return super.toString() + " -> TaxAuthority{" +
                "authorityName='" + authorityName + '\'' +
                ", region='" + region + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}


