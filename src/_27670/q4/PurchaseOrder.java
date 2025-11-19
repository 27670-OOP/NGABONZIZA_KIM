package _27670.q4;

import java.util.Date;

public class PurchaseOrder extends Product {
    private final String poNumber;
    private final Date orderDate;
    private final double totalAmount;

    public PurchaseOrder(int id, Date createdDate, Date updatedDate,
                         String orgName, String address, String contactEmail,
                         String deptName, String deptCode,
                         String supplierName, String supplierTIN, String contact,
                         String productName, double unitPrice, int quantity,
                         String poNumber, Date orderDate, double totalAmount) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode,
                supplierName, supplierTIN, contact,
                productName, unitPrice, quantity);
        requireNonBlank(poNumber, "poNumber");
        requireNotNull(orderDate, "orderDate");
        if (totalAmount <= 0) {
            throw new IllegalArgumentException("totalAmount must be greater than 0");
        }
        this.poNumber = poNumber;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
    }

    public String getPoNumber() {
        return poNumber;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    @Override
    public String toString() {
        return super.toString() + " -> PurchaseOrder{" +
                "poNumber='" + poNumber + '\'' +
                ", orderDate=" + orderDate +
                ", totalAmount=" + totalAmount +
                '}';
    }
}


