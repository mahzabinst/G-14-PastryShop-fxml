package oop.iub.g14pastryshop.nonuser.inHouseDeliveryDriver;

import java.time.LocalDate;

public class StandardDelivery extends DeliveryOrder {
    private String batchId; //{Foreign}

    public StandardDelivery(String orderId, String driverId, String customerName, CustomerAddress deliveryAddress,
                            double codAmount, String deliveryStatus, LocalDate orderDate, String batchId) {
        super(orderId, driverId, customerName, deliveryAddress, codAmount, deliveryStatus, orderDate);
        this.batchId = batchId;
    }

    @Override
    public double calculateTotalBill() {
        return getCodAmount();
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

    public String getBatchId() {
        return batchId;
    }
}