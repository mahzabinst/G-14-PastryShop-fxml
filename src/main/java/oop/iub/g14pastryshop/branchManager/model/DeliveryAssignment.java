package oop.iub.g14pastryshop.branchManager.model;

import oop.iub.g14pastryshop.branchManager.model.BranchActivity;

import java.time.LocalDate;

public class DeliveryAssignment extends BranchActivity {
    private String orderId;
    private String customerName;
    private String customerAddress;
    private String paymentMethod;
    private String driverId;
    private String driverName;
    private String trackingNo;
    private String status; // "Pending", "Ready", "Assigned"

    public DeliveryAssignment(String activityId, String branchId, String branchName, LocalDate activityDate,
                              String orderId, String customerName, String customerAddress,
                              String paymentMethod, String driverId, String driverName, String trackingNo) {
        super(activityId, branchId, branchName, activityDate);
        this.orderId = orderId;
        this.customerName = customerName;
        this.customerAddress = customerAddress;
        this.paymentMethod = paymentMethod;
        this.driverId = driverId;
        this.driverName = driverName;
        this.trackingNo = trackingNo;
        this.status = "Pending";
    }

    @Override
    public double calculateOperationalCost() {
        return 100.0;   // fixed delivery cost
    }

    public String getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public String getCustomerAddress() { return customerAddress; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getDriverId() { return driverId; }
    public String getDriverName() { return driverName; }
    public String getTrackingNo() { return trackingNo; }
    public String getStatus() { return status; }

    public void setDriverId(String driverId) { this.driverId = driverId; }
    public void setDriverName(String driverName) { this.driverName = driverName; }
    public void setStatus(String status) { this.status = status; }
}