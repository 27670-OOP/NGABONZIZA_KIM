package _27670.q3;

import java.util.Date;

public class TaxCategory extends TaxAuthority {
    private final String categoryName;
    private final double rate;
    private final String code;

    public TaxCategory(int id, Date createdDate, Date updatedDate,
                       String authorityName, String region, String email,
                       String categoryName, double rate, String code) {
        super(id, createdDate, updatedDate, authorityName, region, email);
        validateNonBlank(categoryName, "categoryName");
        if (rate <= 0) {
            throw new TaxDataException("rate must be greater than 0");
        }
        validatePattern(code, "[A-Za-z0-9]{3,}", "code must have at least 3 alphanumeric characters");
        this.categoryName = categoryName;
        this.rate = rate;
        this.code = code;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public double getRate() {
        return rate;
    }

    public String getCode() {
        return code;
    }

    @Override
    public String toString() {
        return super.toString() + " -> TaxCategory{" +
                "categoryName='" + categoryName + '\'' +
                ", rate=" + rate +
                ", code='" + code + '\'' +
                '}';
    }
}


