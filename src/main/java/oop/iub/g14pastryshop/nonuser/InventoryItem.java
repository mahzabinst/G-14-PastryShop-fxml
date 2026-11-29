package oop.iub.g14pastryshop.nonuser;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public abstract class InventoryItem implements Expirable, Serializable {
    private static final long serialVersionUID = 1L;
    public static final int LOW_STOCK_LIMIT = 10;

    protected final String itemID;
    protected final String sku;
    protected String name;
    protected double quantity;
    protected double unitPrice;
    protected String conditionStatus;
    protected boolean newlyAdded;
    protected final List<StockBatch> stockBatches = new ArrayList<>();

    protected InventoryItem(
            String itemID,
            String sku,
            String name,
            double quantity,
            double unitPrice,
            String conditionStatus,
            boolean newlyAdded
    ) {
        this.itemID = itemID;
        this.sku = sku;
        this.name = name;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        // CHANGED: Completed the ternary expression that was cut off in the screenshot so it compiles cleanly
        this.conditionStatus = (conditionStatus == null || conditionStatus.isBlank()) ? "Good" : conditionStatus;
        this.newlyAdded = newlyAdded;
    }

    public abstract double calculateValuation();

    // CHANGED: Made checkExpiryStatus() null-safe against null elements or null batch objects
    public boolean checkExpiryStatus() {
        for (StockBatch batch : stockBatches) {
            if (batch != null && batch.isBatchExpired()) {
                return true;
            }
        }
        return false;
    }

    public void addStockBatch(StockBatch batch) {
        if (batch != null) {
            stockBatches.add(batch);
        }
    }

    // ADDED: Low-stock check helper based on LOW_STOCK_LIMIT
    public boolean isLowStock() {
        return this.quantity <= LOW_STOCK_LIMIT;
    }

    // ADDED: Expirable interface method implementation (adjust if Expirable has different method names)
    // CHANGED: Removed @Override since isExpired() is a helper delegating to checkExpiryStatus()
    public boolean isExpired() {
        return checkExpiryStatus();
    }

    // ADDED: Getters and setters so controllers, tables, and subclasses can access fields cleanly
    public String getItemID() {
        return itemID;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public String getConditionStatus() {
        return conditionStatus;
    }

    public void setConditionStatus(String conditionStatus) {
        this.conditionStatus = conditionStatus;
    }

    public boolean isNewlyAdded() {
        return newlyAdded;
    }

    public void setNewlyAdded(boolean newlyAdded) {
        this.newlyAdded = newlyAdded;
    }

    public List<StockBatch> getStockBatches() {
        return stockBatches;
    }
}