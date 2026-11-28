package oop.iub.g14pastryshop.user;

import oop.iub.g14pastryshop.nonuser.InventoryItem;
import oop.iub.g14pastryshop.nonuser.StockBatch;

import java.util.ArrayList;
import java.util.List;

public class InventoryManager extends User {
    private final List<InventoryItem> stockList = new ArrayList<>();

    public InventoryManager(String username) {
        super(username, "INVENTORY MANAGER");
    }

    public InventoryManager(String username, String role) {
        super(username, role);
    }

    public void addItem(InventoryItem item) {
        if (item != null && !stockList.contains(item)) {
            stockList.add(item);
        }
    }

    public List<InventoryItem> getStockList() {
        return stockList;
    }

    public List<InventoryItem> getLowStockItems() {
        List<InventoryItem> lowStock = new ArrayList<>();
        for (InventoryItem item : stockList) {
            if (item != null && item.isLowStock()) {
                lowStock.add(item);
            }
        }
        return lowStock;
    }

    public void restockItem(InventoryItem item, double newQty) {
        if (item != null && newQty > 0) {
            item.setQuantity(item.getQuantity() + newQty);
        }
    }

    public void restockItem(InventoryItem item, double newQty, double newPrice) {
        if (item != null && newQty > 0) {
            item.setQuantity(item.getQuantity() + newQty);
            if (newPrice > 0) {
                item.setUnitPrice(newPrice);
            }
        }
    }

    public void restockItem(InventoryItem item, double newQty, double newPrice, StockBatch batch) {
        if (item == null || newQty <= 0) {
            return;
        }
        restockItem(item, newQty, newPrice);
        if (batch != null) {
            try {
                var addBatchMethod = item.getClass().getMethod("addBatch", StockBatch.class);
                addBatchMethod.invoke(item, batch);
            } catch (Exception ignored) {
            }
        }
    }

    public double calculateVariancePercentage(InventoryItem item, double physicalCount) {
        if (item == null || physicalCount < 0) {
            return 0.0;
        }
        double recordedQty = item.getQuantity();
        if (recordedQty <= 0) {
            return physicalCount == 0 ? 0.0 : 100.0;
        }
        return ((physicalCount - recordedQty) / recordedQty) * 100.0;
    }
}