package _27670.q1;

import java.util.Date;

public final class StockReport extends Inventory {
    private final Date reportDate;
    private final String remarks;

    public StockReport(int id, Date createdDate, Date updatedDate,
                       String warehouseName, String location, String contactNumber,
                       String categoryName, String categoryCode,
                       String supplierName, String supplierEmail, String supplierPhone,
                       String productName, double unitPrice, int stockLimit,
                       int quantityAvailable, int reorderLevel,
                       Date purchaseDate, int purchasedQuantity, String purchaseSupplierName,
                       Date saleDate, int soldQuantity, String customerName,
                       int totalItems, double stockValue,
                       Date reportDate, String remarks) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
                purchaseDate, purchasedQuantity, purchaseSupplierName,
                saleDate, soldQuantity, customerName,
                totalItems, stockValue);
        requireNotNull(reportDate, "reportDate");
        requireNonBlank(remarks, "remarks");
        this.reportDate = reportDate;
        this.remarks = remarks;
    }

    public Date getReportDate() {
        return reportDate;
    }

    public String getRemarks() {
        return remarks;
    }

    public String generateReport() {
        return "Stock Report as of " + reportDate +
                " :: Total Items=" + getTotalItems() +
                ", Stock Value=" + getStockValue() +
                ", Last Sale Quantity=" + getSoldQuantity() +
                ", Remarks=" + remarks;
    }

    @Override
    public String toString() {
        return super.toString() + " -> StockReport{" +
                "reportDate=" + reportDate +
                ", remarks='" + remarks + '\'' +
                '}';
    }
}


