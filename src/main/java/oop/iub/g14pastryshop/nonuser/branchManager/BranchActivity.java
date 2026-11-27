package oop.iub.g14pastryshop.nonuser.branchManager;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class BranchActivity implements HygieneCheckable, Serializable {
    private String activityId;  // {Primary}
    private String branchId;  //{Foreign}
    private String branchName;
    private double baseCost;
    private LocalDate activityDate;
    private HygieneCheck hygieneCheck; // Composition


    public BranchActivity(String activityId, String branchId, String branchName, double baseCost, LocalDate activityDate, HygieneCheck hygieneCheck) {
        this.activityId = activityId;
        this.branchId = branchId;
        this.branchName = branchName;
        this.baseCost = baseCost;
        this.activityDate = activityDate;
        this.hygieneCheck = hygieneCheck;
    }

    public abstract double calculateTotalCost();

    public String getActivityId() {
        return activityId;
    }

    public String getBranchId() {
        return branchId;
    }

    public String getBranchName() {
        return branchName;
    }

    public double getBaseCost() {
        return baseCost;
    }

    public LocalDate getActivityDate() {
        return activityDate;
    }

    public HygieneCheck getHygieneCheck() {
        return hygieneCheck;
    }

    public void setHygieneCheck(HygieneCheck hygieneCheck) {
        this.hygieneCheck = hygieneCheck;
    }
}



