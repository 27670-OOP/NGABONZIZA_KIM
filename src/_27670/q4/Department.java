package _27670.q4;

import java.util.Date;

public class Department extends Organization {
    private final String deptName;
    private final String deptCode;

    public Department(int id, Date createdDate, Date updatedDate,
                      String orgName, String address, String contactEmail,
                      String deptName, String deptCode) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail);
        requireNonBlank(deptName, "deptName");
        requirePattern(deptCode, "[A-Za-z0-9]{3,}", "deptCode must be alphanumeric with at least 3 characters");
        this.deptName = deptName;
        this.deptCode = deptCode;
    }

    public String getDeptName() {
        return deptName;
    }

    public String getDeptCode() {
        return deptCode;
    }

    @Override
    public String toString() {
        return super.toString() + " -> Department{" +
                "deptName='" + deptName + '\'' +
                ", deptCode='" + deptCode + '\'' +
                '}';
    }
}


