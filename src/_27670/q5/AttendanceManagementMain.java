package _27670.q5;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class AttendanceManagementMain {
    private static final String STUDENT_ID = "27670";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);
        try {
            System.out.print("Enter student name: ");
            String studentName = scanner.nextLine();

            System.out.print("Enter student age: ");
            int age = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter attendance status (Present/Absent): ");
            String status = scanner.nextLine();

            System.out.print("Enter total present sessions: ");
            int totalPresent = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter total absent sessions: ");
            int totalAbsent = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter total sessions: ");
            int totalSessions = Integer.parseInt(scanner.nextLine());

            Date baseDate = sdf.parse("2025-05-01");
            AttendanceSummary summary = new AttendanceSummary(
                    5, baseDate, baseDate,
                    "AUCA", "AUC", "Kigali",
                    "Computer Science", "Dr. Head",
                    "OOP", "OOP101", 3,
                    "Prof. Alice", "alice@auca.edu", "0787777777",
                    studentName, "STU001", age,
                    new Date(), "Generics",
                    "STU001", "SESSION01", status,
                    new Date(), "Medical", true,
                    new Date(), totalPresent, totalAbsent
            );

            double percentage = summary.generateSummary(totalSessions);
            System.out.println(STUDENT_ID + " " + summary);
            System.out.println(STUDENT_ID + " Attendance %: " + percentage);
        } catch (IllegalArgumentException | ParseException ex) {
            System.out.println(STUDENT_ID + " Error: " + ex.getMessage());
        } finally {
            scanner.close();
        }
    }
}

