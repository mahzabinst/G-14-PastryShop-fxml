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
        this.conditionStatus = (conditionStatus == null || conditionStatus.isBlank()) ? "Good" : conditionStatus;
        this.newlyAdded = newlyAdded;
    }

    public abstract double calculateValuation();

    @Override
    public boolean checkExpiryStatus() {
        return stockBatches.stream().anyMatch(StockBatch::isBatchExpired);
    }

    public void addStockBatch(StockBatch batch) {
        if (batch != null) {
            stockBatches.add(batch);
        }
    }

    public List<StockBatch> getStockBatches() {
        return stockBatches;
    }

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
    public boolean isLowStock() {
        return quantity <= LOW_STOCK_LIMIT;
    }

    @Override
    public String toString() {
        return name + " [" + sku + "]";
    }
}