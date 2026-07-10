package com.smartcart.backend.model;

public class UserEvent {

    private String eventType;

    public UserEvent() {
    }

    public UserEvent(String eventType) {
        this.eventType = eventType;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }
}