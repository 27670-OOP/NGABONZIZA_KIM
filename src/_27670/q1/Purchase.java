package _27670.q1;

import java.util.Date;

public class Purchase extends StockItem {
    private final Date purchaseDate;
    private final int purchasedQuantity;
    private final String purchaseSupplierName;

    public Purchase(int id, Date createdDate, Date updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone,
                    String productName, double unitPrice, int stockLimit,
                    int quantityAvailable, int reorderLevel,
                    Date purchaseDate, int purchasedQuantity, String purchaseSupplierName) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel);
        requireNotNull(purchaseDate, "purchaseDate");
        if (purchasedQuantity <= 0) {
            throw new IllegalArgumentException("purchasedQuantity must be greater than 0");
        }
        requireNonBlank(purchaseSupplierName, "purchaseSupplierName");
        this.purchaseDate = purchaseDate;
        this.purchasedQuantity = purchasedQuantity;
        this.purchaseSupplierName = purchaseSupplierName;
    }

    public Date getPurchaseDate() {
        return purchaseDate;
    }

    public int getPurchasedQuantity() {
        return purchasedQuantity;
    }

    public String getPurchaseSupplierName() {
        return purchaseSupplierName;
    }

    @Override
    public String toString() {
        return super.toString() + " -> Purchase{" +
                "purchaseDate=" + purchaseDate +
                ", purchasedQuantity=" + purchasedQuantity +
                ", purchaseSupplierName='" + purchaseSupplierName + '\'' +
                '}';
    }
}


