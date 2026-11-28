package oop.iub.g14pastryshop.user;

import java.time.LocalDate;

public class AdvanceCakeBill extends CashierTransaction {
    private static final long serialVersionUID = 1L;

    private String cakeOrderId;
    private double advancePaid;
    private LocalDate deliveryDate;

    public AdvanceCakeBill() {
    }

    public AdvanceCakeBill(String transactionId, String cashierId, String customerName, double totalPrice,
                           String cakeOrderId, double advancePaid, LocalDate deliveryDate) {
        super(transactionId, cashierId, customerName, totalPrice);
        this.cakeOrderId = cakeOrderId;
        this.advancePaid = advancePaid;
        this.deliveryDate = deliveryDate;
    }

    public String getCakeOrderId() {
        return cakeOrderId;
    }

    public void setCakeOrderId(String cakeOrderId) {
        this.cakeOrderId = cakeOrderId;
    }

    public double getAdvancePaid() {
        return advancePaid;
    }

    public void setAdvancePaid(double advancePaid) {
        this.advancePaid = advancePaid;
    }

    public LocalDate getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(LocalDate deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    @Override
    public double calculateDiscount() {
        return getTotalPrice() >= 3000.0 ? getTotalPrice() * 0.05 : 0.0;
    }

    @Override
    public double calculateFinalPayable() {
        return Math.max(0.0, super.calculateFinalPayable() - advancePaid);
    }
}