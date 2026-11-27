package oop.iub.g14pastryshop.nonuser.branchManager;

import java.time.LocalDate;

public class EmployeeShift extends BranchActivity {
    private String employeeId;   // {Foreign}
    private String employeeName;
    private int shiftHours;
    private double hourlyRate;

    public EmployeeShift(String activityId, String branchId, String branchName, double baseCost, LocalDate activityDate, HygieneCheck hygieneCheck, String employeeId, String employeeName, int shiftHours, double hourlyRate) {
        super(activityId, branchId, branchName, baseCost, activityDate, hygieneCheck);
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.shiftHours = shiftHours;
        this.hourlyRate = hourlyRate;
    }
    @Override
    public double calculateTotalCost() {
        return getBaseCost() + (shiftHours * hourlyRate);

    }
    @Override
    public double getHygieneScore(){
        if (getHygieneCheck() != null){
            return getHygieneCheck().getHygieneScore();
        } else{
            return 85.0;
        }
    }
    @Override
    public boolean isHygienePassed(){
        if (getHygieneScore() >= minPassScore) {
            return true;
        } else {
            return false;
        }
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public int getShiftHours() {
        return shiftHours;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }
}
