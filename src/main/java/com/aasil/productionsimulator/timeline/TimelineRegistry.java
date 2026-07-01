package com.aasil.productionsimulator.timeline;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class TimelineRegistry {

    private final List<TimelineEvent> events =
            new ArrayList<>();

    public void addEvent(
            String event
    ) {
        events.add(
                new TimelineEvent(
                        event,
                        System.currentTimeMillis()
                )
        );
    }

    public List<TimelineEvent> getEvents() {
        return events;
    }
}