package oop.iub.g14pastryshop.deliveryDriver.model;

public class ExpressDelivery extends DeliveryOrder {

    private double expressFee;
    private String expressCode;

    public ExpressDelivery(
            String orderId,
            String customerName,
            String customerAddress,
            double expressFee,
            String expressCode) {

        super(orderId, customerName, customerAddress);

        this.expressFee = expressFee;
        this.expressCode = expressCode;
    }

    // Calculate total bill including COD and express fee
    public double calculateExpressTotalBill(double codAmount) {

        return codAmount + expressFee;
    }

    public double getExpressFee() {
        return expressFee;
    }

    public String getExpressCode() {
        return expressCode;
    }

    public void setExpressFee(double expressFee) {
        this.expressFee = expressFee;
    }

    public void setExpressCode(String expressCode) {
        this.expressCode = expressCode;
    }
}