package com.aasil.productionsimulator.fault;

public class FaultStatusResponse {

    private boolean latencyEnabled;
    private long latencyMs;
    private long remainingSeconds;

    public FaultStatusResponse(
            boolean latencyEnabled,
            long latencyMs,
            long remainingSeconds
    ) {
        this.latencyEnabled = latencyEnabled;
        this.latencyMs = latencyMs;
        this.remainingSeconds = remainingSeconds;
    }

    public boolean isLatencyEnabled() {
        return latencyEnabled;
    }

    public long getLatencyMs() {
        return latencyMs;
    }

    public long getRemainingSeconds() {
        return remainingSeconds;
    }
}