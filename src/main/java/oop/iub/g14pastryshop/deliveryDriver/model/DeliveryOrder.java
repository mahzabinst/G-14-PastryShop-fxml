package oop.iub.g14pastryshop.deliveryDriver.model;

import oop.iub.g14pastryshop.branchManager.model.DeliveryAssignment;

import java.io.Serializable;
import java.time.LocalDateTime;

public class DeliveryOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    private String orderId;
    private String customerName;
    private String customerAddress;
    private String deliveryStatus;

    private String delayReason;
    private String driverRemarks;
    private LocalDateTime delayReportedAt;

    private boolean branchManagerNotified;

    // Create from existing DeliveryAssignment
    public DeliveryOrder(DeliveryAssignment assignment) {

        this.orderId = assignment.getOrderId();
        this.customerName = assignment.getCustomerName();
        this.customerAddress = assignment.getCustomerAddress();
        this.deliveryStatus = assignment.getStatus();

        this.delayReason = "";
        this.driverRemarks = "";
        this.branchManagerNotified = false;
    }

    public DeliveryOrder(String orderId, String customerName, String customerAddress) {
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }

    public String getDelayReason() {
        return delayReason;
    }

    public String getDriverRemarks() {
        return driverRemarks;
    }

    public LocalDateTime getDelayReportedAt() {
        return delayReportedAt;
    }

    public boolean isBranchManagerNotified() {
        return branchManagerNotified;
    }

    public void reportDelay(String reason, String remarks) {

        this.deliveryStatus = "Delayed";
        this.delayReason = reason;
        this.driverRemarks = remarks;
        this.delayReportedAt = LocalDateTime.now();
        this.branchManagerNotified = true;
    }
}