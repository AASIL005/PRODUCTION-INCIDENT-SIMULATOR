package com.aasil.productionsimulator;

import lombok.Getter;
import lombok.Setter;
import com.aasil.productionsimulator.fault.FaultRegistry;
import com.aasil.productionsimulator.fault.FaultState;
import com.aasil.productionsimulator.metrics.MetricsRegistry;
import com.aasil.productionsimulator.fault.CircuitBreakerState;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Service;
import com.aasil.productionsimulator.resilience.RetryService;
import com.aasil.productionsimulator.fault.CircuitBreakerStatus;
import com.aasil.productionsimulator.repository.IncidentRepository;
import java.util.*;
@Service
public class IncidentService {

        private final Map<Long, Incident> store = new HashMap<>();
        private final FaultRegistry registry;
        private final MetricsRegistry metricsRegistry;
        private final CircuitBreakerState circuitBreaker;
        private final RetryService retryService;
        private final IncidentRepository repository;

    public IncidentService(
            FaultRegistry registry,
            MetricsRegistry metricsRegistry,
            CircuitBreakerState circuitBreaker,
            RetryService retryService,
            IncidentRepository repository
    ){

        this.registry = registry;
        this.metricsRegistry = metricsRegistry;
        this.circuitBreaker = circuitBreaker;
        this.retryService = retryService;
        this.repository = repository;
    }
    public Incident create(Incident incident){

            simulateLatency();

        repository.save(incident);

        return incident;
        }

        public List<Incident> getAll() {

            if (circuitBreaker.getStatus()
                    == CircuitBreakerStatus.OPEN) {

                throw new RuntimeException(
                        "Circuit Breaker Open"
                );
            }
            metricsRegistry
                    .getMetricsState()
                    .incrementTotalRequests();

            long startTime =
                    System.currentTimeMillis();

            retryService.executeWithRetry(
                    this::simulateLatency
            );

            long responseTime =
                    System.currentTimeMillis()
                            - startTime;

            metricsRegistry
                    .getMetricsState()
                    .recordResponseTime(
                            responseTime
                    );
            return repository.findAll();
        }

        private void simulateLatency() {
            if (circuitBreaker.getStatus()
                    == CircuitBreakerStatus.HALF_OPEN) {

                circuitBreaker.close();
                circuitBreaker.releaseTestRequest();

                System.out.println(
                        "Circuit Breaker Recovered"
                );
            }
            if (circuitBreaker.getStatus()
                    == CircuitBreakerStatus.HALF_OPEN) {

                if (!circuitBreaker
                        .tryAcquireTestRequest()) {

                    throw new RuntimeException(
                            "Circuit Breaker Open"
                    );
                }
            }
            FaultState state = registry.getState();
            if (state.isServiceFailureEnabled()) {

                throw new RuntimeException(
                        "Simulated Failure"
                );
            }

            if (state.isLatencyEnabled()) {
                metricsRegistry
                        .getMetricsState()
                        .incrementSlowRequests();
                if (metricsRegistry
                        .getMetricsState()
                        .getSlowRequests() >= 5) {

                    circuitBreaker.open();
                    circuitBreaker
                            .releaseTestRequest();
                }
                try {
                    Thread.sleep(state.getLatencyMs());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
