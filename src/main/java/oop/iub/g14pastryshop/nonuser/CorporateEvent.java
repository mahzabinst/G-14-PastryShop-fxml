package oop.iub.g14pastryshop.nonuser;

import java.time.LocalDate;

public class CorporateEvent extends EventRequirement {
    private String companyName;
    private double avEquipmentFee;

    public CorporateEvent() {
        super();
    }

    public CorporateEvent(String eventId, String clientEmail, String clientName, int guestCount, LocalDate eventDate, String status, double baseBudget, String companyName, double avEquipmentFee) {
        super(eventId, clientEmail, clientName, guestCount, eventDate, "Corporate", status, baseBudget);
        this.companyName = companyName;
        this.avEquipmentFee = avEquipmentFee;
    }

    @Override
    public double calculateTotalCost() {
        return getBaseBudget() + avEquipmentFee + getEventBudget().calculateBudgetTotal() + calculateTax();
    }

    @Override
    public double calculateTax() {
        return (getBaseBudget() + avEquipmentFee + getEventBudget().calculateBudgetTotal()) * 0.15; // 15% VAT
    }

    @Override
    public boolean approveBudget(double maxAllowed) {
        return calculateTotalCost() <= maxAllowed;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public double getAvEquipmentFee() {
        return avEquipmentFee;
    }

    public void setAvEquipmentFee(double avEquipmentFee) {
        this.avEquipmentFee = avEquipmentFee;
    }
}
