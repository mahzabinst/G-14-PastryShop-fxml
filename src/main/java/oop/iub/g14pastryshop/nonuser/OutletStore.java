package oop.iub.g14pastryshop.nonuser;

import java.io.Serializable; // needed for the "storeData.bin" file handling
import java.time.LocalDate;

//OutletStore superclass has 2 subclasses , no Object of its own (cus its abstract)
public abstract class OutletStore implements Serializable, Auditable {
    protected String storeId; // {primary}
    protected String managerId; //{foreign cuz association ->> with BranchManager user }
    protected String cityZone; // in which city zone the outlet is in
    protected String paymentMethod;
    protected String totalRevenue;
    protected double wastageCost;
    protected LocalDate reportDate; //serializable helps
    protected final double minProfitMargin = 0.15; //(final -->15% fixed for all)


    //zero parameter
    public OutletStore() {
    }

    // parameterized


    public OutletStore(String storeId, String managerId, String cityZone, String paymentMethod, String totalRevenue, double wastageCost, LocalDate reportDate) {
        this.storeId = storeId;
        this.managerId = managerId;
        this.cityZone = cityZone;
        this.paymentMethod = paymentMethod;
        this.totalRevenue = totalRevenue;
        this.wastageCost = wastageCost;
        this.reportDate = reportDate;
    }

    /////abstract method for flagship and std outlet///////
    public abstract double calculateNetProfit();


    //all getters

    public String getStoreId() {
        return storeId;
    }

    public String getManagerId() {
        return managerId;
    }

    public String getCityZone() {
        return cityZone;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getTotalRevenue() {
        return totalRevenue;
    }

    public double getWastageCost() {
        return wastageCost;
    }

    public LocalDate getReportDate() {
        return reportDate;
    }

    public double getMinProfitMargin() {
        return minProfitMargin;
    }


    // valid setters (pf , final cant have setters)


    public void setManagerId(String managerId) {
        this.managerId = managerId;
    }

    public void setCityZone(String cityZone) {
        this.cityZone = cityZone;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setTotalRevenue(String totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public void setWastageCost(double wastageCost) {
        this.wastageCost = wastageCost;
    }

    public void setReportDate(LocalDate reportDate) {
        this.reportDate = reportDate;
    }



}
