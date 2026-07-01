package com.aasil.productionsimulator.fault;

public class FallbackResponse {

    private String message;
    private boolean fallback;

    public FallbackResponse(
            String message,
            boolean fallback
    ) {
        this.message = message;
        this.fallback = fallback;
    }

    public String getMessage() {
        return message;
    }

    public boolean isFallback() {
        return fallback;
    }
}