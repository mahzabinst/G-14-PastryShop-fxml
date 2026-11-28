package oop.iub.g14pastryshop.nonuser.cakeDecorator;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class CakeDecoratingTask implements BarcodeGeneratable, Serializable {
    private String taskId;
    private String customerName;
    private String eventType;
    private LocalDate deliveryDeadline;
    private String status;
    private CakeDesignSpec designSpec;

    public CakeDecoratingTask(String taskId, String customerName, String eventType, LocalDate deliveryDeadline, String status, CakeDesignSpec designSpec) {
        this.taskId = taskId;
        this.customerName = customerName;
        this.eventType = eventType;
        this.deliveryDeadline = deliveryDeadline;
        this.status = status;
        this.designSpec = designSpec;
    }

    public abstract double calculateDecoratingTimeHours();

    public String getTaskId() { return taskId; }
    public void setTaskId(String taskId) { this.taskId = taskId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }

    public LocalDate getDeliveryDeadline() { return deliveryDeadline; }
    public void setDeliveryDeadline(LocalDate deliveryDeadline) { this.deliveryDeadline = deliveryDeadline; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public CakeDesignSpec getDesignSpec() { return designSpec; }
    public void setDesignSpec(CakeDesignSpec designSpec) { this.designSpec = designSpec; }

    @Override
    public String toString() {
        return "Task: " + taskId + " | Customer: " + customerName + " | Status: " + status;
    }
    public String getOrderId() {
        return customerName;
    }

    public LocalDate getDeliveryDate() {
        return deliveryDeadline;
    }

}