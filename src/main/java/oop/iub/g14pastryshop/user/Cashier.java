package oop.iub.g14pastryshop.user;

import java.util.LinkedHashMap;
import java.util.Map;

public class Cashier extends User {

    private final Map<String, Integer> currentOrderItems = new LinkedHashMap<>();
    private double discountRate = 0.0;

    public Cashier(String username) {
        super(username, "CASHIER");
    }

    public Cashier(String username, String role) {
        super(username, role);
    }

    public void addItemToOrder(String itemName, int quantity) {
        if (itemName == null || itemName.isBlank() || quantity <= 0) {
            throw new IllegalArgumentException("Invalid item or quantity");
        }
        currentOrderItems.merge(itemName, quantity, Integer::sum);
    }

    public void removeItemFromOrder(String itemName) {
        currentOrderItems.remove(itemName);
    }

    public void clearOrder() {
        currentOrderItems.clear();
        discountRate = 0.0;
    }

    public void applyDiscountRate(double discountRate) {
        if (discountRate < 0.0 || discountRate > 1.0) {
            throw new IllegalArgumentException("Discount rate must be between 0.0 and 1.0");
        }
        this.discountRate = discountRate;
    }

    public double calculateSubtotal(Map<String, Double> priceCatalog) {
        double subtotal = 0.0;
        for (Map.Entry<String, Integer> entry : currentOrderItems.entrySet()) {
            Double unitPrice = priceCatalog.get(entry.getKey());
            if (unitPrice != null) {
                subtotal += unitPrice * entry.getValue();
            }
        }
        return subtotal;
    }

    public double calculateTotal(Map<String, Double> priceCatalog, double taxRate) {
        double subtotal = calculateSubtotal(priceCatalog);
        double discounted = subtotal * (1.0 - discountRate);
        return discounted * (1.0 + taxRate);
    }

    public double calculateChange(double amountPaid, double totalBill) {
        if (amountPaid < totalBill) {
            throw new IllegalArgumentException("Paid amount is less than total bill");
        }
        return amountPaid - totalBill;
    }

    public Map<String, Integer> getCurrentOrderItems() {
        return Map.copyOf(currentOrderItems);
    }
}
