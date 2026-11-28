package oop.iub.g14pastryshop.nonuser.cakeDecorator;

import java.time.LocalDate;

public class CustomThemeCakeTask extends CakeDecoratingTask {
    private String themeName;
    private String messageOnCake;
    private double extraDecorationCost;

    public CustomThemeCakeTask(String taskId, String customerName, String eventType, LocalDate deliveryDeadline, String status, CakeDesignSpec designSpec, String themeName, String messageOnCake, double extraDecorationCost) {
        super(taskId, customerName, eventType, deliveryDeadline, status, designSpec);
        this.themeName = themeName;
        this.messageOnCake = messageOnCake;
        this.extraDecorationCost = extraDecorationCost;
    }

    public String getThemeName() { return themeName; }
    public void setThemeName(String themeName) { this.themeName = themeName; }

    public String getMessageOnCake() { return messageOnCake; }
    public void setMessageOnCake(String messageOnCake) { this.messageOnCake = messageOnCake; }

    public double getExtraDecorationCost() { return extraDecorationCost; }
    public void setExtraDecorationCost(double extraDecorationCost) { this.extraDecorationCost = extraDecorationCost; }

    @Override
    public double calculateDecoratingTimeHours() {
        return getDesignSpec().getLayers() * 1.5;
    }

    @Override
    public String generateBarcode() {
        return "CUST-" + getTaskId();
    }

    @Override
    public String toString() {
        return super.toString() + " | Theme: " + themeName;
    }
}