package _27670.q1;

import java.util.Date;

public class Category extends Warehouse {
    private final String categoryName;
    private final String categoryCode;

    public Category(int id, Date createdDate, Date updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber);
        requireNonBlank(categoryName, "categoryName");
        requireMatches(categoryCode, "[A-Za-z0-9]{3,}", "categoryCode must be alphanumeric with at least 3 characters");
        this.categoryName = categoryName;
        this.categoryCode = categoryCode;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public String getCategoryCode() {
        return categoryCode;
    }

    @Override
    public String toString() {
        return super.toString() + " -> Category{" +
                "categoryName='" + categoryName + '\'' +
                ", categoryCode='" + categoryCode + '\'' +
                '}';
    }
}


