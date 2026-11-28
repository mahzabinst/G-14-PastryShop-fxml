package oop.iub.g14pastryshop.branchManager.model;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class BranchActivity implements Serializable {

    private static final long serialVersionUID = 1L;

    private String activityId;
    private String branchId;
    private String branchName;
    private LocalDate activityDate;

    public BranchActivity(String activityId, String branchId,
                          String branchName, LocalDate activityDate) {
        this.activityId = activityId;
        this.branchId = branchId;
        this.branchName = branchName;
        this.activityDate = activityDate;
    }

    public abstract double calculateOperationalCost();

    public double getOperationalCost() {
        return calculateOperationalCost();
    }

    public String getActivityId() {
        return activityId;
    }

    public String getBranchId() {
        return branchId;
    }

    public String getBranchName() {
        return branchName;
    }

    public LocalDate getActivityDate() {
        return activityDate;
    }
}