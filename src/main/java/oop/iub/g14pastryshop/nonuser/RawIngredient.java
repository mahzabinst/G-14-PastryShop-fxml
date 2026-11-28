package oop.iub.g14pastryshop.nonuser;

import java.time.LocalDate;

public class RawIngredient extends InventoryItem implements Expirable {
    private static final long serialVersionUID = 1L;

    private final String supplierName;
    private final double unitPrice;
    private final double quantityKg;
    private LocalDate expiryDate;

    public RawIngredient(
            String itemID,
            String sku,
            String name,
            String supplierName,
            double unitPrice,
            double quantityKg,
            LocalDate expiryDate,
            String conditionStatus,
            boolean newlyAdded
    ) {
        super(itemID, sku, name, quantityKg, unitPrice, conditionStatus, newlyAdded);
        this.supplierName = supplierName;
        this.unitPrice = unitPrice;
        this.quantityKg = quantityKg;
        this.expiryDate = expiryDate;
    }

    public double calculateIngreCost() {
        return quantityKg * unitPrice;
    }

    @Override
    public double calculateValuation() {
        return calculateIngreCost();
    }

    @Override
    public boolean checkExpiryStatus() {
        if (expiryDate == null) {
            return false;
        }
        return !expiryDate.isAfter(LocalDate.now());
    }

    public String getSupplierName() {
        return supplierName;
    }

    @Override
    public double getUnitPrice() {
        return unitPrice;
    }

    public double getQuantityKg() {
        return quantityKg;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    @Override
    public String toString() {
        return name + " | Qty: " + quantity + " | Price: " + unitPrice
                + " | Expiry: " + expiryDate
                + " | Health: " + conditionStatus
                + " | New: " + (newlyAdded ? "Yes" : "No");
    }
}