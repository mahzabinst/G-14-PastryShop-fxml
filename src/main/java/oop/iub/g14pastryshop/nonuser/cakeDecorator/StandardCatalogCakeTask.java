package oop.iub.g14pastryshop.nonuser.cakeDecorator;

import java.time.LocalDate;

public class StandardCatalogCakeTask extends CakeDecoratingTask {
    private String catalogCode;
    private String toppingStyle;

    public StandardCatalogCakeTask(String taskId, String customerName, String eventType, LocalDate deliveryDeadline, String status, CakeDesignSpec designSpec, String catalogCode, String toppingStyle) {
        super(taskId, customerName, eventType, deliveryDeadline, status, designSpec);
        this.catalogCode = catalogCode;
        this.toppingStyle = toppingStyle;
    }

    public String getCatalogCode() { return catalogCode; }
    public void setCatalogCode(String catalogCode) { this.catalogCode = catalogCode; }

    public String getToppingStyle() { return toppingStyle; }
    public void setToppingStyle(String toppingStyle) { this.toppingStyle = toppingStyle; }

    @Override
    public double calculateDecoratingTimeHours() {
        return 1.0;
    }

    @Override
    public String generateBarcode() {
        return "STD-" + catalogCode + "-" + getTaskId();
    }

    @Override
    public String toString() {
        return super.toString() + " | Catalog: " + catalogCode + " (" + toppingStyle + ")";
    }
}