package com.aasil.productionsimulator.fault;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FaultState {

    private boolean latencyEnabled;
    private long latencyMs;

    private long startTime;
    private long durationMs;
    private boolean serviceFailureEnabled;

    public boolean isLatencyEnabled() {
        return latencyEnabled;
    }

    public void setLatencyEnabled(boolean latencyEnabled) {
        this.latencyEnabled = latencyEnabled;
    }

    public long getLatencyMs() {
        return latencyMs;
    }

    public void setLatencyMs(long latencyMs) {
        this.latencyMs = latencyMs;
    }

    public long getStartTime() {
        return startTime;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public long getDurationMs() {
        return durationMs;
    }

    public void setDurationMs(long durationMs) {
        this.durationMs = durationMs;
    }
    }
