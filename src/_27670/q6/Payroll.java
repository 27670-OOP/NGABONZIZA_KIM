package _27670.q6;

import java.util.Date;

public class Payroll extends Allowance {
    private final double grossSalary;
    private final double totalDeductions;
    private final double netSalary;

    public Payroll(int id, Date createdDate, Date updatedDate,
                   String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, Date startDate, Date endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double rssbContribution, double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus,
                   double grossSalary, double totalDeductions, double netSalary) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance,
                rssbContribution, payeTax, loanDeduction,
                overtimeHours, overtimeRate, bonus);
        double allowances = getTransportAllowance() + getHousingAllowance() + (getOvertimeHours() * getOvertimeRate()) + getBonus();
        double expectedGross = getBasicPay() + allowances;
        if (Math.abs(expectedGross - grossSalary) > 0.01) {
            throw new IllegalArgumentException("grossSalary must equal basic pay plus allowances");
        }
        double expectedDeductions = getRssbContribution() + getPayeTax() + getLoanDeduction();
        if (Math.abs(expectedDeductions - totalDeductions) > 0.01) {
            throw new IllegalArgumentException("totalDeductions must equal sum of deductions");
        }
        double expectedNet = grossSalary - totalDeductions;
        if (Math.abs(expectedNet - netSalary) > 0.01) {
            throw new IllegalArgumentException("netSalary must equal gross minus deductions");
        }
        this.grossSalary = grossSalary;
        this.totalDeductions = totalDeductions;
        this.netSalary = netSalary;
    }

    public double getGrossSalary() {
        return grossSalary;
    }

    public double getTotalDeductions() {
        return totalDeductions;
    }

    public double getNetSalary() {
        return netSalary;
    }

    @Override
    public String toString() {
        return super.toString() + " -> Payroll{" +
                "grossSalary=" + grossSalary +
                ", totalDeductions=" + totalDeductions +
                ", netSalary=" + netSalary +
                '}';
    }
}


