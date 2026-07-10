package com.smartcart.backend.service;

import com.smartcart.backend.model.UserEvent;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EventStore {

    private final List<UserEvent> events = new ArrayList<>();

    public void addEvent(UserEvent event) {
        events.add(event);
    }

    public List<UserEvent> getEvents() {
        return events;
    }

    public void clearEvents() {
        events.clear();
    }
}