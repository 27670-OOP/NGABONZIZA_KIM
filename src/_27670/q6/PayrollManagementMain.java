package _27670.q6;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class PayrollManagementMain {
    private static final String STUDENT_ID = "27670";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);
        try {
            System.out.print("Enter employee full name: ");
            String fullName = scanner.nextLine();

            System.out.print("Enter base salary: ");
            double baseSalary = Double.parseDouble(scanner.nextLine());

            System.out.print("Enter overtime hours: ");
            double overtimeHours = Double.parseDouble(scanner.nextLine());

            System.out.print("Enter overtime rate: ");
            double overtimeRate = Double.parseDouble(scanner.nextLine());

            System.out.print("Enter bonus amount: ");
            double bonus = Double.parseDouble(scanner.nextLine());

            Date baseDate = sdf.parse("2025-06-01");
            double basicPay = baseSalary;
            double transportAllowance = 50000;
            double housingAllowance = 150000;
            double rssbContribution = basicPay * 0.05;
            double payeTax = basicPay * 0.2;
            double loanDeduction = 30000;
            double grossSalary = basicPay + transportAllowance + housingAllowance + (overtimeHours * overtimeRate) + bonus;
            double totalDeductions = rssbContribution + payeTax + loanDeduction;
            double netSalary = grossSalary - totalDeductions;

            Payslip payslip = new Payslip(
                    6, baseDate, baseDate,
                    "RSSB Corp", "R001", "12345678", "payroll@rssbcorp.com",
                    "Finance", "FIN01", "Manager Jean",
                    1001, fullName, "Analyst", baseSalary, true,
                    6, 2025, baseDate, baseDate,
                    basicPay, transportAllowance, housingAllowance,
                    rssbContribution, payeTax, loanDeduction,
                    overtimeHours, overtimeRate, bonus,
                    grossSalary, totalDeductions, netSalary,
                    "PS" + System.currentTimeMillis(), new Date()
            );

            System.out.println(STUDENT_ID + " " + payslip);
            System.out.println(STUDENT_ID + " " + payslip.generatePayslip());
        } catch (IllegalArgumentException | ParseException ex) {
            System.out.println(STUDENT_ID + " Error: " + ex.getMessage());
        } finally {
            scanner.close();
        }
    }
}

