package oop.iub.g14pastryshop.nonuser;

import java.io.Serializable;
// need serializable for storesData.bin file
public class WastageReport implements Serializable {
    private  String reportId;
    private double wastageAmount; //how much the wastage is its a internal thing
    private String wastageReason; //(expired or damaged : info from invM and kitchead)

    //zero constructor

    public WastageReport() {
    }

    //parameterized constructor

    public WastageReport( String reportId, double wastageAmount, String wastageReason) {
        this.reportId = reportId;

        this.wastageAmount = wastageAmount;
        this.wastageReason = wastageReason;
    }


    //all getters

    public String getReportId() {
        return reportId;
    }

    public double getWastageAmount() {
        return wastageAmount;
    }

    public String getWastageReason() {
        return wastageReason;
    }


    //valid setters


    public void setWastageAmount(double wastageAmount) {
        this.wastageAmount = wastageAmount;
    }

    public void setWastageReason(String wastageReason) {
        this.wastageReason = wastageReason;
    }

    //tostring

    @Override
    public String toString() {
        return getWastageSummary(); //why not normal tostring?-> cuz the data are arranged as like tostring for summary display

    }

    //custom public method
    public String getWastageSummary(){
        return "Report Id='" + this.reportId + '\'' +
                ", Wastage Amount=" + this.wastageAmount +
                ", Wastage Reason='" + this.wastageReason;


    }


}
