package oop.iub.g14pastryshop.branchManager.model;

import java.time.LocalDate;

public class EmployeeShift extends BranchActivity {
    private String employeeId;   // {Foreign}
    private String employeeName;
    private String shiftType;    // Morning, Evening or Night
    private int shiftHours;
    private double hourlyRate;

    public EmployeeShift(String activityId, String branchId, String branchName, LocalDate activityDate,
                         String employeeId, String employeeName, String shiftType,
                         int shiftHours, double hourlyRate) {
        super(activityId, branchId, branchName, activityDate);
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.shiftType = shiftType;
        this.shiftHours = shiftHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateOperationalCost() {
        return shiftHours * hourlyRate;
    }

    public String getEmployeeId() { return employeeId; }
    public String getEmployeeName() { return employeeName; }
    public String getShiftType() { return shiftType; }
    public int getShiftHours() { return shiftHours; }
    public double getHourlyRate() { return hourlyRate; }
}