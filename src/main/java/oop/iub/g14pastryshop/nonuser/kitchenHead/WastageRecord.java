package oop.iub.g14pastryshop.nonuser.kitchenHead;

import java.io.Serializable;
public class WastageRecord implements Serializable {
    private String wastageId;
    private String ingredientName;
    private double wastedAmount;
    private String reason;

    public WastageRecord(String wastageId, String ingredientName, double wastedAmount, String reason) {
        this.wastageId = wastageId;
        this.ingredientName = ingredientName;
        this.wastedAmount = wastedAmount;
        this.reason = reason;

}
    public String getWastageId() { return wastageId; }
    public void setWastageId(String wastageId) { this.wastageId = wastageId; }

    public String getIngredientName() { return ingredientName; }
    public void setIngredientName(String ingredientName) { this.ingredientName = ingredientName; }

    public double getWastedAmount() { return wastedAmount; }
    public void setWastedAmount(double wastedAmount) { this.wastedAmount = wastedAmount; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    @Override
    public String toString() {
        return ingredientName + " (" + wastedAmount + ") - " + reason;
    }
}

