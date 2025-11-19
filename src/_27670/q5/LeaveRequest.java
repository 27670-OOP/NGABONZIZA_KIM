package _27670.q5;

import java.util.Date;

public class LeaveRequest extends AttendanceRecord {
    private final Date requestDate;
    private final String reason;
    private final boolean approved;

    public LeaveRequest(int id, Date createdDate, Date updatedDate,
                        String institutionName, String code, String address,
                        String departmentName, String departmentHead,
                        String courseName, String courseCode, int credits,
                        String instructorName, String email, String phone,
                        String studentName, String studentID, int age,
                        Date sessionDate, String topic,
                        String recordStudentID, String sessionID, String status,
                        Date requestDate, String reason, boolean approved) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead,
                courseName, courseCode, credits,
                instructorName, email, phone,
                studentName, studentID, age,
                sessionDate, topic,
                recordStudentID, sessionID, status);
        requireNotNull(requestDate, "requestDate");
        requireNonBlank(reason, "reason");
        this.requestDate = requestDate;
        this.reason = reason;
        this.approved = approved;
    }

    public Date getRequestDate() {
        return requestDate;
    }

    public String getReason() {
        return reason;
    }

    public boolean isApproved() {
        return approved;
    }

    @Override
    public String toString() {
        return super.toString() + " -> LeaveRequest{" +
                "requestDate=" + requestDate +
                ", reason='" + reason + '\'' +
                ", approved=" + approved +
                '}';
    }
}


