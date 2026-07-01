package com.aasil.productionsimulator.metrics;

public class MetricsState {

    private long totalRequests;
    private long slowRequests;
    private long totalResponseTimeMs;
    private long maxResponseTimeMs;

    public long getTotalRequests() {
        return totalRequests;
    }

    public void incrementTotalRequests() {
        totalRequests++;
    }

    public long getSlowRequests() {
        return slowRequests;
    }

    public void incrementSlowRequests() {
        slowRequests++;
    }
    public void recordResponseTime(
            long responseTimeMs
    ) {

        totalResponseTimeMs += responseTimeMs;

        if (responseTimeMs > maxResponseTimeMs) {
            maxResponseTimeMs = responseTimeMs;
        }
    }
    public long getAverageResponseTimeMs() {

        if (totalRequests == 0) {
            return 0;
        }

        return totalResponseTimeMs / totalRequests;
    }
    public long getMaxResponseTimeMs()
    {
        return maxResponseTimeMs;
    }
    public void resetSlowRequests() {
        slowRequests = 0;
    }
}