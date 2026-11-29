package oop.iub.g14pastryshop.nonuser;

import java.io.Serializable;

public class EventBudget implements Serializable {
    private static final long serialVersionUID = 1L;

    private String budgetId;
    private double cateringCost;
    private double venueCost;
    private double decorationCost;

    public EventBudget() {}

    public EventBudget(String budgetId, double cateringCost, double venueCost, double decorationCost) {
        this.budgetId = budgetId;
        this.cateringCost = cateringCost;
        this.venueCost = venueCost;
        this.decorationCost = decorationCost;
    }

    public double calculateBudgetTotal() {
        return cateringCost + venueCost + decorationCost;
    }

    public String getBudgetId() { return budgetId; }
    public double getCateringCost() { return cateringCost; }
    public void setCateringCost(double cateringCost) { this.cateringCost = cateringCost; }
    public double getVenueCost() { return venueCost; }
    public void setVenueCost(double venueCost) { this.venueCost = venueCost; }
    public double getDecorationCost() { return decorationCost; }
    public void setDecorationCost(double decorationCost) { this.decorationCost = decorationCost; }
}
