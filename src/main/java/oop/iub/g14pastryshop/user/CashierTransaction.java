package oop.iub.g14pastryshop.user;

import java.io.Serializable;

public class CashierTransaction implements Serializable, Taxable {
    private static final long serialVersionUID = 1L;

    private String transactionId;
    private String cashierId;
    private String customerName;
    private double totalPrice;

    public CashierTransaction() {
    }

    public CashierTransaction(String transactionId, String cashierId, String customerName, double totalPrice) {
        this.transactionId = transactionId;
        this.cashierId = cashierId;
        this.customerName = customerName;
        this.totalPrice = totalPrice;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getCashierId() {
        return cashierId;
    }

    public void setCashierId(String cashierId) {
        this.cashierId = cashierId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public double calculateDiscount() {
        return 0.0;
    }

    public double calculateVAT() {
        double discounted = Math.max(0.0, totalPrice - calculateDiscount());
        return discounted * 0.05;
    }

    @Override
    public double computeSalesTax() {
        return calculateVAT();
    }

    public double calculateFinalPayable() {
        double discounted = Math.max(0.0, totalPrice - calculateDiscount());
        return discounted + calculateVAT();
    }
}