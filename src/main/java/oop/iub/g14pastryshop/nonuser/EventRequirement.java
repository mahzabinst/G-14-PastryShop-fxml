package oop.iub.g14pastryshop.nonuser;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class EventRequirement implements Approvable, Serializable {
    private static final long serialVersionUID = 1L;
    private static final double MIN_DEPOSIT_RATIO = 0.20; // 20% minimum deposit ratio

    private String eventId;
    private String clientEmail;
    private String clientName;
    private int guestCount;
    private LocalDate eventDate;
    private String eventType;
    private String status;
    private double baseBudget;
    private EventBudget eventBudget; // Composition (1 to 1)

    public EventRequirement() {}

    public EventRequirement(String eventId, String clientEmail, String clientName, int guestCount,
                            LocalDate eventDate, String eventType, String status, double baseBudget) {
        this.eventId = eventId;
        this.clientEmail = clientEmail;
        this.clientName = clientName;
        this.guestCount = guestCount;
        this.eventDate = eventDate;
        this.eventType = eventType;
        this.status = status;
        this.baseBudget = baseBudget;
        this.eventBudget = new EventBudget(eventId + "1234", 0.0, 0.0, 0.0);
    }

    public abstract double calculateTotalCost();

    public String getEventId() { return eventId; }
    public String getClientEmail() { return clientEmail; }
    public String getClientName() { return clientName; }
    public int getGuestCount() { return guestCount; }
    public LocalDate getEventDate() { return eventDate; }
    public String getEventType() { return eventType; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public double getBaseBudget() { return baseBudget; }
    public void setBaseBudget(double baseBudget) { this.baseBudget = baseBudget; }
    public EventBudget getEventBudget() { return eventBudget; }
    public void setEventBudget(EventBudget eventBudget) { this.eventBudget = eventBudget; }
    public static double getMinDepositRatio() { return MIN_DEPOSIT_RATIO; }
}
