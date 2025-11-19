package _27670.q3;

import java.util.Date;

public final class TaxRecord extends Payment {
    private final String receiptNo;
    private final double totalTax;
    private static final double DEFAULT_CREDITS = 100.0;

    public TaxRecord(int id, Date createdDate, Date updatedDate,
                     String authorityName, String region, String email,
                     String categoryName, double rate, String code,
                     String tin, String taxpayerName, String address,
                     String employerName, String employerTIN, String contact,
                     String employeeName, double salary, String employeeTIN,
                     String declarationMonth, double totalIncome,
                     Date assessmentDate, double assessedTax,
                     Date paymentDate, double paymentAmount,
                     String receiptNo, double totalTax) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code,
                tin, taxpayerName, address,
                employerName, employerTIN, contact,
                employeeName, salary, employeeTIN,
                declarationMonth, totalIncome,
                assessmentDate, assessedTax,
                paymentDate, paymentAmount);
        validateNonBlank(receiptNo, "receiptNo");
        if (totalTax < 0) {
            throw new TaxDataException("totalTax must be >= 0");
        }
        this.receiptNo = receiptNo;
        this.totalTax = totalTax;
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public double getTotalTax() {
        return totalTax;
    }

    public double computeTax() {
        double rate = getRate();
        if (rate <= 0) {
            rate = 0.15;
        }
        double calculated = (getSalary() * rate) - DEFAULT_CREDITS;
        return Math.max(0, calculated);
    }

    @Override
    public String toString() {
        return super.toString() + " -> TaxRecord{" +
                "receiptNo='" + receiptNo + '\'' +
                ", totalTax=" + totalTax +
                '}';
    }
}


