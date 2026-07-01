package com.aasil.productionsimulator.metrics;

public class HealthResponse {

    private HealthStatus status;

    public HealthResponse(HealthStatus status) {
        this.status = status;
    }

    public HealthStatus getStatus() {
        return status;
    }

    public void setStatus(HealthStatus status) {
        this.status = status;
    }
}