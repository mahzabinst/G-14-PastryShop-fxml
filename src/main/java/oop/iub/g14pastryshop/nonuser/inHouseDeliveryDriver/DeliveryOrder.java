package oop.iub.g14pastryshop.nonuser.inHouseDeliveryDriver;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class DeliveryOrder implements Serializable {
    private String orderId;
    private String driverId;
    private String customerName;
    private CustomerAddress deliveryAddress;
    private double codAmount;
    private String deliveryStatus;
    private LocalDate orderDate;

    public DeliveryOrder(String orderId, String driverId, String customerName, CustomerAddress deliveryAddress,
                         double codAmount, String deliveryStatus, LocalDate orderDate) {
        this.orderId = orderId;
        this.driverId = driverId;
        this.customerName = customerName;
        this.deliveryAddress = deliveryAddress;
        this.codAmount = codAmount;
        this.deliveryStatus = deliveryStatus;
        this.orderDate = orderDate;
    }

    public abstract double calculateTotalBill();
    public abstract boolean checkAddress();
    public abstract boolean checkItems();
    public abstract boolean checkDeliveryOTP(String otp);

    public String getOrderId() { return orderId; }
    public String getDriverId() { return driverId; }
    public String getCustomerName() { return customerName; }
    public CustomerAddress getDeliveryAddress() { return deliveryAddress; }
    public double getCodAmount() { return codAmount; }
    public String getDeliveryStatus() { return deliveryStatus; }
    public LocalDate getOrderDate() { return orderDate; }
}