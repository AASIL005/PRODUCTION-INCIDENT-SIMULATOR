package com.aasil.productionsimulator.controller;

import com.aasil.productionsimulator.fault.FaultRegistry;
import com.aasil.productionsimulator.metrics.HealthResponse;
import com.aasil.productionsimulator.metrics.HealthStatus;
import com.aasil.productionsimulator.metrics.MetricsRegistry;
import com.aasil.productionsimulator.metrics.MetricsState;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MetricsController {

    private final FaultRegistry faultRegistry;
    private final MetricsRegistry metricsRegistry;

    public MetricsController(
            MetricsRegistry metricsRegistry,
            FaultRegistry faultRegistry
    ) {
        this.metricsRegistry = metricsRegistry;
        this.faultRegistry = faultRegistry;
    }

    @GetMapping("/metrics")
    public MetricsState getMetrics() {
        return metricsRegistry.getMetricsState();
    }

    @GetMapping("/health")
    public HealthResponse getHealth() {

        if (faultRegistry
                .getState()
                .isLatencyEnabled()) {

            return new HealthResponse(
                    HealthStatus.DEGRADED
            );
        }
        return new HealthResponse(
                HealthStatus.HEALTHY
        );
    }
}