package oop.iub.g14pastryshop.nonuser;

import java.io.Serializable; /// needed for the "storeData.bin" file handling
import java.time.LocalDate;

///OutletStore superclass has 2 subclasses , no Object of its own (cus its abstract)
public abstract class OutletStore implements Serializable, Auditable {
    protected String storeId; // {primary}
    protected String managerId; //{foreign cuz association ->> with BranchManager user }
    /// bM own managerId field is primary
    /* outlet cannot run by itself it needs a bM */
    protected String cityZone; // in which city zone the outlet is in
    protected String paymentMethod;
    protected double totalRevenue;
    protected double wastageCost;
    protected LocalDate reportDate; //serializable helps
    protected final double minProfitMargin = 0.15; //(final -->15% fixed for all)
    protected boolean taxPaid; // by default False



    ///zero parameter
    public OutletStore() {
    }

    ///parameterized

    public OutletStore(String storeId, String managerId, String cityZone, String paymentMethod, double totalRevenue, double wastageCost, LocalDate reportDate, boolean taxPaid) {
        this.storeId = storeId;
        this.managerId = managerId;
        this.cityZone = cityZone;
        this.paymentMethod = paymentMethod;
        this.totalRevenue = totalRevenue;
        this.wastageCost = wastageCost;
        this.reportDate = reportDate;
        this.taxPaid = taxPaid;
    }

    /////abstract method for flagship and std outlet///////
    public abstract double calculateNetProfit();


    ///all getters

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

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public double getWastageCost() {
        return wastageCost;
    }

    public LocalDate getReportDate() {
        return reportDate;
    }

    public void setTaxPaid(boolean taxPaid) {
        this.taxPaid = taxPaid;
    }

    public double getMinProfitMargin() {
        return minProfitMargin;


    }


    /// valid setters (pf , final cant have setters)


    public void setManagerId(String managerId) {
        this.managerId = managerId;
    }

    public void setCityZone(String cityZone) {
        this.cityZone = cityZone;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setTotalRevenue(double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public void setWastageCost(double wastageCost) {
        this.wastageCost = wastageCost;
    }

    public void setReportDate(LocalDate reportDate) {
        this.reportDate = reportDate;
    }

    /// /need to override the isTaxPaid inherited method ////
    /// why override ? --> inherited method don't have body , but OutletStore had to return at least a T/F
    /// if OutletStore has this override , the subclasses can inherit,
    @Override
    public boolean isTaxPaid(){
        return this.taxPaid;
    }


    }





