package oop.iub.g14pastryshop.deliveryDriver.model;

import java.io.Serializable;
import java.time.LocalDate;

public class AssignedDelivery implements Serializable {

    private static final long serialVersionUID = 1L;

    private String orderId;
    private LocalDate orderDate;
    private String orderStatus;        // Pending, Out for Delivery, Delivered
    private String pickupBranch;
    private String customerName;
    private String customerContact;
    private String deliveryAddress;
    private String landmark;
    private String deliveryNote;
    private String scheduledTime;
    private String paymentMethod;
    private double totalAmount;
    private String orderItems;
    private String cakeInstruction;
    private String assignmentStatus;   // Assigned, Accepted
    private String driverId;           // {Foreign}

    public AssignedDelivery(String orderId, LocalDate orderDate, String orderStatus,
                            String pickupBranch, String customerName, String customerContact,
                            String deliveryAddress, String landmark, String deliveryNote,
                            String scheduledTime, String paymentMethod, double totalAmount,
                            String orderItems, String cakeInstruction,
                            String assignmentStatus, String driverId) {
        this.orderId = orderId;
        this.orderDate = orderDate;
        this.orderStatus = orderStatus;
        this.pickupBranch = pickupBranch;
        this.customerName = customerName;
        this.customerContact = customerContact;
        this.deliveryAddress = deliveryAddress;
        this.landmark = landmark;
        this.deliveryNote = deliveryNote;
        this.scheduledTime = scheduledTime;
        this.paymentMethod = paymentMethod;
        this.totalAmount = totalAmount;
        this.orderItems = orderItems;
        this.cakeInstruction = cakeInstruction;
        this.assignmentStatus = assignmentStatus;
        this.driverId = driverId;
    }

    // Amount the driver must collect: only for Cash on Delivery orders
    public double getCodAmount() {
        if (paymentMethod.equals("Cash on Delivery")) {
            return totalAmount;
        }
        return 0;
    }

    public String getOrderId() { return orderId; }
    public LocalDate getOrderDate() { return orderDate; }
    public String getOrderStatus() { return orderStatus; }
    public String getPickupBranch() { return pickupBranch; }
    public String getCustomerName() { return customerName; }
    public String getCustomerContact() { return customerContact; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public String getLandmark() { return landmark; }
    public String getDeliveryNote() { return deliveryNote; }
    public String getScheduledTime() { return scheduledTime; }
    public String getPaymentMethod() { return paymentMethod; }
    public double getTotalAmount() { return totalAmount; }
    public String getOrderItems() { return orderItems; }
    public String getCakeInstruction() { return cakeInstruction; }
    public String getAssignmentStatus() { return assignmentStatus; }
    public String getDriverId() { return driverId; }
}