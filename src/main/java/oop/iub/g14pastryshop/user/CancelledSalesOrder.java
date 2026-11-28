package oop.iub.g14pastryshop.user;

public class CancelledSalesOrder extends CashierTransaction {
    private static final long serialVersionUID = 1L;

    private String cancelOrderId;
    private String cancellationReason;
    private double refundAmount;

    public CancelledSalesOrder() {
    }

    public CancelledSalesOrder(String transactionId, String cashierId, String customerName, double totalPrice,
                               String cancelOrderId, String cancellationReason, double refundAmount) {
        super(transactionId, cashierId, customerName, totalPrice);
        this.cancelOrderId = cancelOrderId;
        this.cancellationReason = cancellationReason;
        this.refundAmount = refundAmount;
    }

    public String getCancelOrderId() {
        return cancelOrderId;
    }

    public void setCancelOrderId(String cancelOrderId) {
        this.cancelOrderId = cancelOrderId;
    }

    public String getCancellationReason() {
        return cancellationReason;
    }

    public void setCancellationReason(String cancellationReason) {
        this.cancellationReason = cancellationReason;
    }

    public double getRefundAmount() {
        return refundAmount;
    }

    public void setRefundAmount(double refundAmount) {
        this.refundAmount = refundAmount;
    }

    public boolean processRefund() {
        return refundAmount > 0.0 && cancellationReason != null && !cancellationReason.trim().isEmpty();
    }

    @Override
    public double calculateDiscount() {
        return 0.0;
    }

    @Override
    public double calculateVAT() {
        return 0.0;
    }

    @Override
    public double calculateFinalPayable() {
        return -Math.abs(refundAmount);
    }
}
