package _27670.q5;

import java.util.Date;

public final class AttendanceSummary extends LeaveRequest {
    private final Date reportDate;
    private final int totalPresent;
    private final int totalAbsent;

    public AttendanceSummary(int id, Date createdDate, Date updatedDate,
                             String institutionName, String code, String address,
                             String departmentName, String departmentHead,
                             String courseName, String courseCode, int credits,
                             String instructorName, String email, String phone,
                             String studentName, String studentID, int age,
                             Date sessionDate, String topic,
                             String recordStudentID, String sessionID, String status,
                             Date requestDate, String reason, boolean approved,
                             Date reportDate, int totalPresent, int totalAbsent) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead,
                courseName, courseCode, credits,
                instructorName, email, phone,
                studentName, studentID, age,
                sessionDate, topic,
                recordStudentID, sessionID, status,
                requestDate, reason, approved);
        requireNotNull(reportDate, "reportDate");
        if (totalPresent < 0 || totalAbsent < 0) {
            throw new IllegalArgumentException("totals must be >= 0");
        }
        this.reportDate = reportDate;
        this.totalPresent = totalPresent;
        this.totalAbsent = totalAbsent;
    }

    public Date getReportDate() {
        return reportDate;
    }

    public int getTotalPresent() {
        return totalPresent;
    }

    public int getTotalAbsent() {
        return totalAbsent;
    }

    public double generateSummary(int totalSessions) {
        if (totalSessions <= 0) {
            throw new IllegalArgumentException("totalSessions must be > 0");
        }
        return (double) totalPresent / totalSessions * 100;
    }

    @Override
    public String toString() {
        return super.toString() + " -> AttendanceSummary{" +
                "reportDate=" + reportDate +
                ", totalPresent=" + totalPresent +
                ", totalAbsent=" + totalAbsent +
                '}';
    }
}


