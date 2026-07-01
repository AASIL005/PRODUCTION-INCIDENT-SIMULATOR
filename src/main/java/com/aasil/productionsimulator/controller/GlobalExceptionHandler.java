package com.aasil.productionsimulator.controller;

import com.aasil.productionsimulator.fault.FallbackResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<FallbackResponse>
    handleRuntimeException(
            RuntimeException ex
    ) {

        if ("Circuit Breaker Open"
                .equals(ex.getMessage())) {

            return ResponseEntity
                    .status(503)
                    .body(
                            new FallbackResponse(
                                    "Service temporarily degraded",
                                    true
                            )
                    );
        }

        throw ex;
    }
}