package oop.iub.g14pastryshop.nonuser;


public class PreparationTracker {

    public String updateStatus(String currentStatus) {
        return "Status updated to: " + currentStatus;
    }

    public String updateStatus(String currentStatus, int daysRemaining) {
        return "Status: " + currentStatus + " (" + daysRemaining + " days left)";
    }

    public String updateStatus(String currentStatus, int daysRemaining, String assignedRider) {
        return "Status: " + currentStatus + " | Days left: " + daysRemaining + " | Assigned Rider: " + assignedRider;
    }
}
