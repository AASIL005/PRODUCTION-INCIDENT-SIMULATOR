package com.aasil.productionsimulator.timeline;

public class TimelineEvent {

    private String event;
    private long timestamp;

    public TimelineEvent(
            String event,
            long timestamp
    ) {
        this.event = event;
        this.timestamp = timestamp;
    }

    public String getEvent() {
        return event;
    }

    public long getTimestamp() {
        return timestamp;
    }
}