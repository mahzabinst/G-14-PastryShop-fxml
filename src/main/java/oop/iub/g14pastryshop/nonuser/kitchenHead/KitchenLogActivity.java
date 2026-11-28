package oop.iub.g14pastryshop.nonuser.kitchenHead;
import java.io.Serializable;
import java.time.LocalDate;

public abstract class KitchenLogActivity implements SafetyAuditable,Serializable{
    private String logId;
    private String staffInCharge;
    private double batchQuantity;
    private LocalDate logDate;
    private String status;

    public KitchenLogActivity(String logId, String staffInCharge, double batchQuantity, LocalDate logDate, String status) {
        this.logId = logId;
        this.staffInCharge = staffInCharge;
        this.batchQuantity = batchQuantity;
        this.logDate = logDate;
        this.status = status;

}
    public abstract double calculateOperationalCost();

    public String getLogId() { return logId; }
    public void setLogId(String logId) { this.logId = logId; }

    public String getStaffInCharge() { return staffInCharge; }
    public void setStaffInCharge(String staffInCharge) { this.staffInCharge = staffInCharge; }

    public double getBatchQuantity() { return batchQuantity; }
    public void setBatchQuantity(double batchQuantity) { this.batchQuantity = batchQuantity; }

    public LocalDate getLogDate() { return logDate; }
    public void setLogDate(LocalDate logDate) { this.logDate = logDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Log ID: " + logId + " | Staff: " + staffInCharge + " | Status: " + status;
    }
}

