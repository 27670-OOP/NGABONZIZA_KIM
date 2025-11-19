package _27670.q3;

import java.util.Date;

public class TaxDeclaration extends Employee {
    private final String declarationMonth;
    private final double totalIncome;

    public TaxDeclaration(int id, Date createdDate, Date updatedDate,
                          String authorityName, String region, String email,
                          String categoryName, double rate, String code,
                          String tin, String taxpayerName, String address,
                          String employerName, String employerTIN, String contact,
                          String employeeName, double salary, String employeeTIN,
                          String declarationMonth, double totalIncome) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code,
                tin, taxpayerName, address,
                employerName, employerTIN, contact,
                employeeName, salary, employeeTIN);
        validateNonBlank(declarationMonth, "declarationMonth");
        if (totalIncome < 0) {
            throw new TaxDataException("totalIncome must be >= 0");
        }
        this.declarationMonth = declarationMonth;
        this.totalIncome = totalIncome;
    }

    public String getDeclarationMonth() {
        return declarationMonth;
    }

    public double getTotalIncome() {
        return totalIncome;
    }

    @Override
    public String toString() {
        return super.toString() + " -> TaxDeclaration{" +
                "declarationMonth='" + declarationMonth + '\'' +
                ", totalIncome=" + totalIncome +
                '}';
    }
}


