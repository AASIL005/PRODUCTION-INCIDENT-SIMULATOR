package com.aasil.productionsimulator.fault;

import org.springframework.stereotype.Component;
import java.util.concurrent.atomic.AtomicBoolean;

@Component
public class CircuitBreakerState {


    private long openedAt;
    private final AtomicBoolean testRequestRunning =
            new AtomicBoolean(false);
    private CircuitBreakerStatus status =
            CircuitBreakerStatus.CLOSED;
    public boolean isOpen() {
        return status ==
                CircuitBreakerStatus.OPEN;
    }
    public void open() {

        this.status =
                CircuitBreakerStatus.OPEN;

        this.openedAt =
                System.currentTimeMillis();
    }
    public void close() {

        this.status =
                CircuitBreakerStatus.CLOSED;
    }
    public long getOpenedAt() {
        return openedAt;
    }
    public CircuitBreakerStatus getStatus() {
        return status;
    }
    public void halfOpen() {

        this.status =
                CircuitBreakerStatus.HALF_OPEN;
    }
    public boolean tryAcquireTestRequest() {

        return testRequestRunning
                .compareAndSet(
                        false,
                        true
                );
    }
    public void releaseTestRequest() {

        testRequestRunning.set(false);
    }
}