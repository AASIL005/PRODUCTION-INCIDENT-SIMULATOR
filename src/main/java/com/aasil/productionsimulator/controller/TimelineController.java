package com.aasil.productionsimulator.controller;

import com.aasil.productionsimulator.timeline.TimelineEvent;
import com.aasil.productionsimulator.timeline.TimelineRegistry;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TimelineController {

    private final TimelineRegistry registry;

    public TimelineController(
            TimelineRegistry registry
    ) {
        this.registry = registry;
    }

    @GetMapping("/timeline")
    public List<TimelineEvent> getTimeline() {
        return registry.getEvents();
    }
}