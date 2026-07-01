package com.aasil.productionsimulator.fault;

import com.aasil.productionsimulator.fault.FaultRegistry;
import com.aasil.productionsimulator.fault.FaultState;
import com.aasil.productionsimulator.timeline.TimelineRegistry;
import org.springframework.web.bind.annotation.*;

    @RestController
    @RequestMapping("/faults")
    public class FaultController {

        private final FaultRegistry registry;
        private final TimelineRegistry timelineRegistry;

        public FaultController(FaultRegistry registry, TimelineRegistry timelineRegistry)
        {
            this.registry = registry;
            this.timelineRegistry = timelineRegistry;
        }

        @GetMapping("/latency/{latencyMs}/{durationMs}")
        public String enableLatency(
                @PathVariable long latencyMs,
                @PathVariable long durationMs
        ) {

            FaultState state = registry.getState();

            state.setLatencyEnabled(true);
            timelineRegistry.addEvent(
                    "LATENCY_ENABLED"
            );
            state.setLatencyMs(latencyMs);

            state.setStartTime(
                    System.currentTimeMillis()
            );

            state.setDurationMs(durationMs);

            return "Latency enabled";
        }

        @GetMapping("/latency/off")
        public String disableLatency() {

            FaultState state = registry.getState();

            state.setLatencyEnabled(false);
            state.setLatencyMs(0);

            return "Latency disabled";
        }
        @GetMapping("/status")
        public FaultStatusResponse getStatus() {

            FaultState state = registry.getState();

            long remainingSeconds = 0;

            if (state.isLatencyEnabled()) {

                long elapsed =
                        System.currentTimeMillis()
                                - state.getStartTime();

                long remainingMs =
                        state.getDurationMs()
                                - elapsed;

                remainingSeconds =
                        Math.max(0, remainingMs / 1000);
            }

            return new FaultStatusResponse(
                    state.isLatencyEnabled(),
                    state.getLatencyMs(),
                    remainingSeconds
            );
        }
        @PostMapping(
                "/failure/{enabled}"
        )
        public String serviceFailure(
                @PathVariable boolean enabled
        ) {

            registry
                    .getState()
                    .setServiceFailureEnabled(
                            enabled
                    );

            return "Service Failure = "
                    + enabled;
        }
    }

