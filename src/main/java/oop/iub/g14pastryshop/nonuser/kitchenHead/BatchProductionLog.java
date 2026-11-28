package oop.iub.g14pastryshop.nonuser.kitchenHead;

import java.time.LocalDate;
public class BatchProductionLog extends KitchenLogActivity{
    private String batchNumber;
    private String recipeName;
    private WastageRecord wastageRecord;

    public BatchProductionLog(String logId, String staffInCharge, double batchQuantity, LocalDate logDate, String status, String batchNumber, String recipeName) {
        super(logId, staffInCharge, batchQuantity, logDate, status);
        this.batchNumber = batchNumber;
        this.recipeName = recipeName;

}
    public String getBatchNumber() { return batchNumber; }
    public void setBatchNumber(String batchNumber) { this.batchNumber = batchNumber; }

    public String getRecipeName() { return recipeName; }
    public void setRecipeName(String recipeName) { this.recipeName = recipeName; }

    public WastageRecord getWastageRecord() { return wastageRecord; }
    public void setWastageRecord(WastageRecord wastageRecord) { this.wastageRecord = wastageRecord; }

    @Override
    public double calculateOperationalCost() {
        return getBatchQuantity() * 150.0;
    }

    @Override
    public String generateSafetyAuditSummary() {
        return "Batch " + batchNumber + " (" + recipeName + ") passed safety check.";
    }

    @Override
    public boolean isHazardFree() {
        return true;
    }

    @Override
    public String toString() {
        return super.toString() + " | Batch: " + batchNumber + " | Recipe: " + recipeName;
    }
}
