package com.smartcart.backend.service;

import com.smartcart.backend.dto.ClassificationResponse;
import com.smartcart.backend.engine.RuleEngine;
import com.smartcart.backend.model.UserEvent;
import org.springframework.stereotype.Service;

@Service
public class RuleEngineService {

    private final EventStore eventStore;

    public RuleEngineService(EventStore eventStore) {
        this.eventStore = eventStore;
    }

    public void addEvent(UserEvent event) {
        eventStore.addEvent(event);
    }

    public ClassificationResponse getClassification() {
        return RuleEngine.classify(eventStore.getEvents());
    }

    public void reset() {
        eventStore.clearEvents();
    }
}