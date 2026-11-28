package oop.iub.g14pastryshop.user;

public class CounterSaleBill extends CashierTransaction {
    private static final long serialVersionUID = 1L;

    private String receiptId;
    private boolean isMember;
    private String paymentMethod;

    public CounterSaleBill() {
    }

    public CounterSaleBill(String transactionId, String cashierId, String customerName, double totalPrice,
                           String receiptId, boolean isMember, String paymentMethod) {
        super(transactionId, cashierId, customerName, totalPrice);
        this.receiptId = receiptId;
        this.isMember = isMember;
        this.paymentMethod = paymentMethod;
    }

    public String getReceiptId() {
        return receiptId;
    }

    public void setReceiptId(String receiptId) {
        this.receiptId = receiptId;
    }

    public boolean isMember() {
        return isMember;
    }

    public void setMember(boolean member) {
        isMember = member;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    @Override
    public double calculateDiscount() {
        return isMember ? getTotalPrice() * 0.10 : 0.0;
    }
}