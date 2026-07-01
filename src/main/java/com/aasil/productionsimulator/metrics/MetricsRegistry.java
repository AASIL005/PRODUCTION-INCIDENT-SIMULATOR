package com.aasil.productionsimulator.metrics;

import org.springframework.stereotype.Component;

@Component
public class MetricsRegistry {

    private final MetricsState metricsState =
            new MetricsState();

    public MetricsState getMetricsState() {
        return metricsState;
    }
}