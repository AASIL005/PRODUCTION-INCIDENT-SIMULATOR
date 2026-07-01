package com.aasil.productionsimulator.scheduler;

import com.aasil.productionsimulator.fault.FaultRegistry;
import com.aasil.productionsimulator.fault.FaultState;
import com.aasil.productionsimulator.timeline.TimelineRegistry;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class FaultRecoveryScheduler {
    private final FaultRegistry registry;
    private final TimelineRegistry timelineRegistry;

    public FaultRecoveryScheduler(FaultRegistry registry,TimelineRegistry timelineRegistry) {
        this.registry = registry;
        this.timelineRegistry = timelineRegistry;
    }

    @Scheduled(fixedRate = 1000)
    public void recoverFaults() {
        System.out.println("Scheduler running...");

        FaultState state = registry.getState();

        if (!state.isLatencyEnabled()) {
            return;
        }

        long currentTime =
                System.currentTimeMillis();

        long elapsed =
                currentTime - state.getStartTime();

        if (elapsed >= state.getDurationMs()) {

            timelineRegistry.addEvent(
                    "LATENCY_RECOVERED"
            );
            state.setLatencyEnabled(false);
            state.setLatencyMs(0);

            System.out.println(
                    "Latency fault recovered automatically."
            );
        }
    }
}

