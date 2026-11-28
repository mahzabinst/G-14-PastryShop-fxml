package oop.iub.g14pastryshop.nonuser.inHouseDeliveryDriver;

import java.time.LocalDate;

public class ExpressDelivery extends DeliveryOrder {
    private double expressFee;
    private String expressCode;

    public ExpressDelivery(String orderId, String driverId, String customerName, CustomerAddress deliveryAddress,
                           double codAmount, String deliveryStatus, LocalDate orderDate,
                           double expressFee, String expressCode) {
        super(orderId, driverId, customerName, deliveryAddress, codAmount, deliveryStatus, orderDate);
        this.expressFee = expressFee;
        this.expressCode = expressCode;
    }

    @Override
    public double calculateTotalBill() {
        return getCodAmount() + expressFee;
    }

    @Override
    public boolean checkAddress() {
        return getDeliveryAddress() != null && getDeliveryAddress().isValidAddress();
    }

    @Override
    public boolean checkItems() {
        return getOrderId() != null && !getOrderId().isEmpty();
    }

    @Override
    public boolean checkDeliveryOTP(String otp) {
        return otp != null && otp.length() == 4;
    }

    public double getExpressFee() { return expressFee; }
    public String getExpressCode() { return expressCode; }
}