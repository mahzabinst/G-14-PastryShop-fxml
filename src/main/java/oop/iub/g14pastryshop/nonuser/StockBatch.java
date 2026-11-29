package oop.iub.g14pastryshop.nonuser;

import java.io.Serializable;
import java.time.LocalDate;

public class StockBatch implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String batchId;
    private double quantity;
    private LocalDate expiryDate;

    public StockBatch(String batchId, double quantity, LocalDate expiryDate) {
        this.batchId = batchId;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
    }

    public boolean isBatchExpired() {
        // ADDED: Null check to prevent NullPointerException if expiryDate is null
        if (expiryDate == null) {
            return false;
        }
        return !expiryDate.isAfter(LocalDate.now());
    }

    public String getBatchId() {
        return batchId;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }
}