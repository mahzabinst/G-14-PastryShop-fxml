package oop.iub.g14pastryshop.user;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Cashier {
    private String cashierId;
    private List<CashierTransaction> transactions;

    public Cashier() {
        this.cashierId = "CASHIER-01";
        this.transactions = new ArrayList<>();
    }

    public Cashier(String cashierId) {
        this.cashierId = cashierId;
        this.transactions = new ArrayList<>();
    }

    public String getCashierId() {
        return cashierId;
    }

    public void setCashierId(String cashierId) {
        this.cashierId = cashierId;
    }

    public List<CashierTransaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<CashierTransaction> transactions) {
        this.transactions = transactions;
    }

    public CounterSaleBill createCounterSaleBill(String transactionId, String customerName,
                                                 double totalPrice, String receiptId,
                                                 boolean isMember, String paymentMethod) {
        if (transactionId == null || transactionId.trim().isEmpty()) {
            throw new IllegalArgumentException("Transaction ID cannot be empty.");
        }
        if (customerName == null || customerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be empty.");
        }
        if (totalPrice <= 0) {
            throw new IllegalArgumentException("Total price must be greater than zero.");
        }

        CounterSaleBill bill = new CounterSaleBill(
                transactionId.trim(),
                cashierId,
                customerName.trim(),
                totalPrice,
                receiptId,
                isMember,
                paymentMethod
        );
        transactions.add(bill);
        return bill;
    }

    public AdvanceCakeBill createAdvanceCakeBill(String transactionId, String customerName,
                                                 double totalPrice, String cakeOrderId,
                                                 double advancePaid, LocalDate deliveryDate) {
        if (transactionId == null || transactionId.trim().isEmpty()) {
            throw new IllegalArgumentException("Transaction ID cannot be empty.");
        }
        if (totalPrice <= 0) {
            throw new IllegalArgumentException("Total cake price must be greater than zero.");
        }
        if (advancePaid < 0 || advancePaid > totalPrice) {
            throw new IllegalArgumentException("Advance paid must be between 0 and total price.");
        }

        AdvanceCakeBill cakeBill = new AdvanceCakeBill(
                transactionId.trim(),
                cashierId,
                customerName.trim(),
                totalPrice,
                cakeOrderId,
                advancePaid,
                deliveryDate
        );
        transactions.add(cakeBill);
        return cakeBill;
    }

    public CancelledSalesOrder cancelOrderAndRefund(String transactionId, String customerName,
                                                    double totalPrice, String cancelOrderId,
                                                    String cancellationReason, double refundAmount) {
        CancelledSalesOrder cancelledOrder = new CancelledSalesOrder(
                transactionId,
                cashierId,
                customerName,
                totalPrice,
                cancelOrderId,
                cancellationReason,
                refundAmount
        );

        if (!cancelledOrder.processRefund()) {
            throw new IllegalArgumentException("Invalid refund amount or cancellation reason.");
        }

        transactions.add(cancelledOrder);
        return cancelledOrder;
    }

    public double calculateTotalTax(Taxable taxableItem) {
        if (taxableItem == null) {
            return 0.0;
        }
        return taxableItem.computeSalesTax();
    }

    public double calculateShiftTotalSales() {
        double total = 0.0;
        for (CashierTransaction tx : transactions) {
            if (!(tx instanceof CancelledSalesOrder)) {
                total += tx.calculateFinalPayable();
            }
        }
        return total;
    }
}