package oop.iub.g14pastryshop.nonuser;

public class WasteLossEntry {
    private String lossId;     // {primary}
    private String itemName;
    private double lossAmount;
    private String reason;

    public WasteLossEntry(String lossId, String itemName, double lossAmount, String reason) {
        this.lossId = lossId;
        this.itemName = itemName;
        this.lossAmount = lossAmount;
        this.reason = reason;
    }

    public String getLossId() {
        return lossId;
    }
    public String getItemName() {
        return itemName;
    }
    public double getLossAmount() {
        return lossAmount;
    }
    public String getReason() {
        return reason;
    }
}

