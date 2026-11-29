package oop.iub.g14pastryshop.user;

import oop.iub.g14pastryshop.nonuser.EventRequirement;

import java.io.Serializable;
import java.util.ArrayList;

public class EventManager implements Serializable {
    private static final long serialVersionUID = 1L;

    private String managerId;
    private String fullName;
    private ArrayList<EventRequirement> managedEvents; // Aggregation

    public EventManager() {
        this.managedEvents = new ArrayList<>();
    }

    public EventManager(String managerId, String fullName) {
        this.managerId = managerId;
        this.fullName = fullName;
        this.managedEvents = new ArrayList<>();
    }

    public void addEvent(EventRequirement event) {
        if (event != null) {
            managedEvents.add(event);
        }
    }

    public String getManagerId() {
        return managerId;
    }

    public String getFullName() {
        return fullName;
    }

    public ArrayList<EventRequirement> getManagedEvents() {
        return managedEvents;
    }
}
