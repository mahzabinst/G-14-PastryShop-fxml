package oop.iub.g14pastryshop.nonuser.inHouseDeliveryDriver;

import java.time.LocalDate;

public class StandardDelivery extends DeliveryOrder{
    private String batchId; //{Foreign}

    public StandardDelivery(String orderId, String driverId, String customerName, CustomerAddress deliveryAddress, double codAmount, String deliveryStatus, LocalDate orderDate, String batchId) {
        super(orderId, driverId, customerName, deliveryAddress, codAmount, deliveryStatus, orderDate);
        this.batchId = batchId;
    }
    @Override
    public double calculateTotalBill(){
        return getCodAmount() + deliveryFee;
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
        if (getOrderId() != null && !getOrderId().isEmpty()){
            return true;
        } else{
            return false;
        }
    }

    @Override
    public boolean checkDeliveryOTP(String otp){
        if (otp != null && otp.length() ==4){
            return true;
        } else{
            return false;
        }
    }

    public String getBatchId() {
        return batchId;
    }
}
