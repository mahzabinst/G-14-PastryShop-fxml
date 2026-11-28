package oop.iub.g14pastryshop.nonuser;

public class RawIngredient extends InventoryItem implements Expirable {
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
        return quantityKg * unitPrice;
    }

    @Override
    public boolean checkExpiryStatus() {
        for (StockBatch batch : stockBatches) {
            if (batch.isBatchExpired()) {
                return true;
            }
        }
        return false;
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