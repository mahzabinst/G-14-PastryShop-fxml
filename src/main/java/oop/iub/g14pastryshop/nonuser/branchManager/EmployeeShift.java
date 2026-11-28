package oop.iub.g14pastryshop.nonuser.branchManager;

import oop.iub.g14pastryshop.branchManager.model.BranchActivity;

import java.time.LocalDate;

public class EmployeeShift extends BranchActivity {
    private String employeeId;   // {Foreign}
    private String employeeName;
    private int shiftHours;
    private double hourlyRate;

    public EmployeeShift(String activityId, String branchId, String branchName, LocalDate activityDate,
                         String employeeId, String employeeName, int shiftHours, double hourlyRate) {
        super(activityId, branchId, branchName, activityDate);
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.shiftHours = shiftHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateOperationalCost() {
        return shiftHours * hourlyRate;
    }

    public String getEmployeeId() { return employeeId; }
    public String getEmployeeName() { return employeeName; }
    public int getShiftHours() { return shiftHours; }
    public double getHourlyRate() { return hourlyRate; }
}