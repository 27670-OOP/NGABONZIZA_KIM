package _27670.q5;

import java.util.Date;

public class AttendanceRecord extends ClassSession {
    private final String recordStudentID;
    private final String sessionID;
    private final String status;

    public AttendanceRecord(int id, Date createdDate, Date updatedDate,
                            String institutionName, String code, String address,
                            String departmentName, String departmentHead,
                            String courseName, String courseCode, int credits,
                            String instructorName, String email, String phone,
                            String studentName, String studentID, int age,
                            Date sessionDate, String topic,
                            String recordStudentID, String sessionID, String status) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead,
                courseName, courseCode, credits,
                instructorName, email, phone,
                studentName, studentID, age,
                sessionDate, topic);
        requireNonBlank(recordStudentID, "recordStudentID");
        requireNonBlank(sessionID, "sessionID");
        if (!"Present".equalsIgnoreCase(status) && !"Absent".equalsIgnoreCase(status)) {
            throw new IllegalArgumentException("status must be Present or Absent");
        }
        this.recordStudentID = recordStudentID;
        this.sessionID = sessionID;
        this.status = status;
    }

    public String getRecordStudentID() {
        return recordStudentID;
    }

    public String getSessionID() {
        return sessionID;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return super.toString() + " -> AttendanceRecord{" +
                "recordStudentID='" + recordStudentID + '\'' +
                ", sessionID='" + sessionID + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}


