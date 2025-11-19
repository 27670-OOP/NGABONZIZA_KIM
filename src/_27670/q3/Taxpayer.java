package _27670.q3;

import java.util.Date;

public class Taxpayer extends TaxCategory {
    private final String tin;
    private final String taxpayerName;
    private final String address;

    public Taxpayer(int id, Date createdDate, Date updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code);
        validatePattern(tin, "\\d{9}", "TIN must be exactly 9 digits");
        validateNonBlank(taxpayerName, "taxpayerName");
        validateNonBlank(address, "address");
        this.tin = tin;
        this.taxpayerName = taxpayerName;
        this.address = address;
    }

    public String getTin() {
        return tin;
    }

    public String getTaxpayerName() {
        return taxpayerName;
    }

    public String getAddress() {
        return address;
    }

    @Override
    public String toString() {
        return super.toString() + " -> Taxpayer{" +
                "tin='" + tin + '\'' +
                ", taxpayerName='" + taxpayerName + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}


