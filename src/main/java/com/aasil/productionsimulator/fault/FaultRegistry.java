package com.aasil.productionsimulator.fault;

import org.springframework.stereotype.Component;
    @Component
    public class FaultRegistry {

        private final FaultState state = new FaultState();

        public FaultState getState() {
            return state;
        }
    }

