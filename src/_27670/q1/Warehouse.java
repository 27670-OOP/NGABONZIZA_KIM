package _27670.q1;

import java.util.Date;

public class Warehouse extends Entity {
    private final String warehouseName;
    private final String location;
    private final String contactNumber;

    public Warehouse(int id, Date createdDate, Date updatedDate,
                     String warehouseName, String location, String contactNumber) {
        super(id, createdDate, updatedDate);
        requireNonBlank(warehouseName, "warehouseName");
        requireNonBlank(location, "location");
        requireMatches(contactNumber, "\\d{10}", "contactNumber must be 10 digits");
        this.warehouseName = warehouseName;
        this.location = location;
        this.contactNumber = contactNumber;
    }

    public String getWarehouseName() {
        return warehouseName;
    }

    public String getLocation() {
        return location;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    @Override
    public String toString() {
        return super.toString() + " -> Warehouse{" +
                "warehouseName='" + warehouseName + '\'' +
                ", location='" + location + '\'' +
                ", contactNumber='" + contactNumber + '\'' +
                '}';
    }
}


