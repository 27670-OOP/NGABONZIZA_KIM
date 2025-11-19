package _27670.q1;

import java.util.Date;

public class Product extends Supplier {
    private final String productName;
    private final double unitPrice;
    private final int stockLimit;

    public Product(int id, Date createdDate, Date updatedDate,
                   String warehouseName, String location, String contactNumber,
                   String categoryName, String categoryCode,
                   String supplierName, String supplierEmail, String supplierPhone,
                   String productName, double unitPrice, int stockLimit) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone);
        requireNonBlank(productName, "productName");
        if (unitPrice <= 0) {
            throw new IllegalArgumentException("unitPrice must be greater than 0");
        }
        if (stockLimit < 0) {
            throw new IllegalArgumentException("stockLimit must be >= 0");
        }
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.stockLimit = stockLimit;
    }

    public String getProductName() {
        return productName;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getStockLimit() {
        return stockLimit;
    }

    @Override
    public String toString() {
        return super.toString() + " -> Product{" +
                "productName='" + productName + '\'' +
                ", unitPrice=" + unitPrice +
                ", stockLimit=" + stockLimit +
                '}';
    }
}


