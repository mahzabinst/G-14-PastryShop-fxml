package oop.iub.g14pastryshop.nonuser;

public class SalaryCalculator {
    private static final double DEFAULT_TAX_RATE = 0.05;
    private String employeeId;
    private double baseSalary;
    private double bonus;
    private double overtimePay;
    private double deductions;

    public String getEmployeeId() {
        return employeeId;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public double getBonus() {
        return bonus;
    }

    public double getOvertimePay() {
        return overtimePay;
    }

    public double getDeductions() {
        return deductions;
    }

    public double calculateSalary(double baseSalary) {
        return baseSalary - (baseSalary * DEFAULT_TAX_RATE);
    }

    public double calculateSalary(double baseSalary, double bonus) {
        return (baseSalary + bonus) - ((baseSalary + bonus) * DEFAULT_TAX_RATE);
    }

    public double calculateSalary(double baseSalary, double bonus, double overtimePay, double deductions) {
        double gross = baseSalary + bonus + overtimePay;
        return (gross - deductions) - (gross * DEFAULT_TAX_RATE);
}
}
