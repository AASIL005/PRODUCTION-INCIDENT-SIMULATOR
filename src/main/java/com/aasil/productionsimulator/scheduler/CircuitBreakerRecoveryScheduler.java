package com.aasil.productionsimulator.scheduler;

import com.aasil.productionsimulator.fault.CircuitBreakerState;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.aasil.productionsimulator.metrics.MetricsRegistry;

@Component
public class CircuitBreakerRecoveryScheduler {

    private final CircuitBreakerState circuitBreaker;
    private final MetricsRegistry metricsRegistry;

    public CircuitBreakerRecoveryScheduler(
            CircuitBreakerState circuitBreaker,
            MetricsRegistry metricsRegistry
    ) {
        this.circuitBreaker = circuitBreaker;
        this.metricsRegistry = metricsRegistry;
    }
    @Scheduled(fixedRate = 1000)
    public void recoverCircuitBreaker() {

        if (!circuitBreaker.isOpen()) {
            return;
        }

        long elapsed =
                System.currentTimeMillis()
                        - circuitBreaker.getOpenedAt();

        if (elapsed >= 20000) {

            circuitBreaker.halfOpen();

            metricsRegistry
                    .getMetricsState()
                    .resetSlowRequests();

            System.out.println(
                    "Circuit Breaker Closed"
            );
    }
}}