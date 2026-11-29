package oop.iub.g14pastryshop.nonuser.model;

import java.io.Serializable;

public class BranchProduct implements Serializable {

    private static final long serialVersionUID = 1L;

    private String itemId;
    private String productName;
    private int stockQty;
    private String availabilityStatus;

    public BranchProduct(String itemId, String productName,
                         int stockQty, String availabilityStatus) {
        this.itemId = itemId;
        this.productName = productName;
        this.stockQty = stockQty;
        this.availabilityStatus = availabilityStatus;
    }

    public String getItemId() {
        return itemId;
    }

    public String getProductName() {
        return productName;
    }

    public int getStockQty() {
        return stockQty;
    }

    public String getAvailabilityStatus() {
        return availabilityStatus;
    }

    public void setAvailabilityStatus(String availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }
}