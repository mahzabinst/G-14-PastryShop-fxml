package oop.iub.g14pastryshop.nonuser.inHouseDeliveryDriver;

import java.time.LocalDate;

public class ExpressDelivery extends DeliveryOrder{
    private double expressFee;
    private String expressCode;

    public ExpressDelivery(String orderId, String driverId, String customerName, CustomerAddress deliveryAddress, double codAmount, String deliveryStatus, LocalDate orderDate, double expressFee, String expressCode) {
        super(orderId, driverId, customerName, deliveryAddress, codAmount, deliveryStatus, orderDate);
        this.expressFee = expressFee;
        this.expressCode = expressCode;
    }

    @Override
    public double calculateTotalBill(){
        return getCodAmount() + deliveryFee + expressFee;
    }
    @Override
    public boolean checkAddress(){
        if (getDeliveryAddress() != null && getDeliveryAddress().isValidAddress()) {
            return true;
        } else {
            return false;
        }
    }
    @Override
    public boolean checkItems(){
        if (getOrderId() != null && !getOrderId().isEmpty()) {
            return true;
        } else {
            return false;
        }
    }
    @Override
    public boolean checkDeliveryOTP(String otp){
        if (otp != null && otp.length() == 4) {
            return true;
        } else {
            return false;
        }
    }

    public double getExpressFee() {
        return expressFee;
    }

    public String getExpressCode() {
        return expressCode;
    }
}
