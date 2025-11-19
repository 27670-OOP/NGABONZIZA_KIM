package _27670.q6;

import java.util.Date;

public class Department extends Organization {
    private final String deptName;
    private final String deptCode;
    private final String managerName;

    public Department(int id, Date createdDate, Date updatedDate,
                      String orgName, String orgCode, String rssbNumber, String contactEmail,
                      String deptName, String deptCode, String managerName) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail);
        requireNonBlank(deptName, "deptName");
        requirePattern(deptCode, ".{3,}", "deptCode must have at least 3 characters");
        requireNonBlank(managerName, "managerName");
        this.deptName = deptName;
        this.deptCode = deptCode;
        this.managerName = managerName;
    }

    public String getDeptName() {
        return deptName;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public String getManagerName() {
        return managerName;
    }

    @Override
    public String toString() {
        return super.toString() + " -> Department{" +
                "deptName='" + deptName + '\'' +
                ", deptCode='" + deptCode + '\'' +
                ", managerName='" + managerName + '\'' +
                '}';
    }
}


