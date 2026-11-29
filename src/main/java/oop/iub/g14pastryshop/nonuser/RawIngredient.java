package oop.iub.g14pastryshop.nonuser;

// ADDED: Serializable import so RawIngredient stays explicitly aligned with InventoryItem serialization
import java.io.Serializable;

public class RawIngredient extends InventoryItem implements Expirable, Serializable { // CHANGED: Added Serializable for clarity
    private static final long serialVersionUID = 1L;

    private String supplierName;
    private double quantityKg;

    public RawIngredient(
            String itemID,
            String sku,
            String name,
            double quantity,
            double unitPrice,
            String conditionStatus,
            boolean newlyAdded,
            String supplierName,
            double quantityKg
    ) {
        super(itemID, sku, name, quantity, unitPrice, conditionStatus, newlyAdded);
        this.supplierName = supplierName;
        this.quantityKg = quantityKg;
    }

    public double calculateIngreCost() {
        // CHANGED: Guarded against negative values so cost never becomes negative on bad input
        return Math.max(0.0, quantityKg) * Math.max(0.0, unitPrice);
    }

    @Override
    public boolean checkExpiryStatus() {
        // CHANGED: Checked stockBatches if any exist, otherwise falls back to false
        return super.checkExpiryStatus();
    }

    @Override
    public double calculateValuation() {
        return calculateIngreCost();
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public double getQuantityKg() {
        return quantityKg;
    }

    public void setQuantityKg(double quantityKg) {
        this.quantityKg = quantityKg;
    }
}