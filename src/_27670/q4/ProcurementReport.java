package _27670.q4;

import java.util.Date;

public final class ProcurementReport extends Invoice {
    private final Date reportDate;
    private final String summary;

    public ProcurementReport(int id, Date createdDate, Date updatedDate,
                             String orgName, String address, String contactEmail,
                             String deptName, String deptCode,
                             String supplierName, String supplierTIN, String contact,
                             String productName, double unitPrice, int quantity,
                             String poNumber, Date orderDate, double totalAmount,
                             Date deliveryDate, String deliveredBy,
                             String inspectorName, String status, String remarks,
                             String invoiceNo, double invoiceAmount,
                             Date reportDate, String summary) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode,
                supplierName, supplierTIN, contact,
                productName, unitPrice, quantity,
                poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy,
                inspectorName, status, remarks,
                invoiceNo, invoiceAmount);
        requireNotNull(reportDate, "reportDate");
        requireNonBlank(summary, "summary");
        this.reportDate = reportDate;
        this.summary = summary;
    }

    public Date getReportDate() {
        return reportDate;
    }

    public String getSummary() {
        return summary;
    }

    public double calculateTotal(Invoice[] invoices) {
        if (invoices == null || invoices.length == 0) {
            return 0;
        }
        double total = 0;
        for (Invoice invoice : invoices) {
            if (invoice != null) {
                total += invoice.getInvoiceAmount();
            }
        }
        return total;
    }

    @Override
    public String toString() {
        return super.toString() + " -> ProcurementReport{" +
                "reportDate=" + reportDate +
                ", summary='" + summary + '\'' +
                '}';
    }
}


