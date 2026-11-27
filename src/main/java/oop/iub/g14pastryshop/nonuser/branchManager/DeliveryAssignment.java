package oop.iub.g14pastryshop.nonuser.branchManager;

import java.time.LocalDate;

public class DeliveryAssignment extends BranchActivity{
    private String driverName;
    private double distanceKm;
    private String trackingNo;

    public DeliveryAssignment(String activityId, String branchId, String branchName, double baseCost, LocalDate activityDate, HygieneCheck hygieneCheck, String driverName, double distanceKm, String trackingNo) {
        super(activityId, branchId, branchName, baseCost, activityDate, hygieneCheck);
        this.driverName = driverName;
        this.distanceKm = distanceKm;
        this.trackingNo = trackingNo;
    }

    @Override
    public double calculateTotalCost(){
        return getBaseCost() + (distanceKm * 15.0);
    }

    @Override
    public double getHygieneScore(){
        if (getHygieneCheck() != null){
            return getHygieneCheck().getHygieneScore();
        } else{
            return 90.0;
        }
    }
    @Override
    public boolean isHygienePassed(){
        if (getHygieneScore() >= minPassScore){
            return true;
        } else{
            return false;
        }
    }

    public String getDriverName() {
        return driverName;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public String getTrackingNo() {
        return trackingNo;
    }
}
