package oop.iub.g14pastryshop.nonuser;

import java.time.LocalDate;

public class SocialEvent extends EventRequirement {
    private String partyThemeName;
    private String cakeFlavor;
    private int cakeTiers;
    private double cakeCustomizationFee;

    public SocialEvent() {
        super();
    }

    public SocialEvent(String eventId, String clientEmail, String clientName, int guestCount, LocalDate eventDate, String status, double baseBudget,
                       String partyThemeName, String cakeFlavor, int cakeTiers, double cakeCustomizationFee) {
        super(eventId, clientEmail, clientName, guestCount, eventDate, "Social", status, baseBudget);
        this.partyThemeName = partyThemeName;
        this.cakeFlavor = cakeFlavor;
        this.cakeTiers = cakeTiers;
        this.cakeCustomizationFee = cakeCustomizationFee;
    }

    @Override
    public double calculateTotalCost() {
        return getBaseBudget() + cakeCustomizationFee + getEventBudget().calculateBudgetTotal() + calculateTax();
    }

    @Override
    public double calculateTax() {
        return (getBaseBudget() + cakeCustomizationFee + getEventBudget().calculateBudgetTotal()) * 0.05; // 5% Tax
    }

    @Override
    public boolean approveBudget(double maxAllowed) {
        return calculateTotalCost() <= maxAllowed;
    }

    public String getPartyThemeName() {
        return partyThemeName;
    }

    public void setPartyThemeName(String partyThemeName) {
        this.partyThemeName = partyThemeName;
    }

    public String getCakeFlavor() {
        return cakeFlavor;
    }

    public void setCakeFlavor(String cakeFlavor) {
        this.cakeFlavor = cakeFlavor;
    }

    public int getCakeTiers() {
        return cakeTiers;
    }

    public void setCakeTiers(int cakeTiers) {
        this.cakeTiers = cakeTiers;
    }

    public double getCakeCustomizationFee() {
        return cakeCustomizationFee;
    }

    public void setCakeCustomizationFee(double cakeCustomizationFee) {
        this.cakeCustomizationFee = cakeCustomizationFee;
    }
}
