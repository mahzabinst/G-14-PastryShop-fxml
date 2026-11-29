package oop.iub.g14pastryshop.nonuser;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

public class EventSchedule implements Serializable {
    private static final long serialVersionUID = 1L;

    private String scheduleId;
    private LocalDate deliveryDate;
    private LocalTime deliveryTime;
    private LocalDate setupDate;

    public EventSchedule() {
    }

    public EventSchedule(String scheduleId, LocalDate deliveryDate, LocalTime deliveryTime, LocalDate setupDate) {
        this.scheduleId = scheduleId;
        this.deliveryDate = deliveryDate;
        this.deliveryTime = deliveryTime;
        this.setupDate = setupDate;
    }

    public boolean isValidSchedule() {
        if (setupDate == null || deliveryDate == null) return false;
        return !setupDate.isAfter(deliveryDate) && !setupDate.isBefore(LocalDate.now());
    }

    public String getScheduleId() {
        return scheduleId;
    }

    public LocalDate getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(LocalDate deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public LocalTime getDeliveryTime() {
        return deliveryTime;
    }

    public void setDeliveryTime(LocalTime deliveryTime) {
        this.deliveryTime = deliveryTime;
    }

    public LocalDate getSetupDate() {
        return setupDate;
    }

    public void setSetupDate(LocalDate setupDate) {
        this.setupDate = setupDate;
    }
}
