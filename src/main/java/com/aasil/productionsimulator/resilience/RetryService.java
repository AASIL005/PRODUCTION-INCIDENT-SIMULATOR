package com.aasil.productionsimulator.resilience;

import org.springframework.stereotype.Service;

@Service
public class RetryService {

    public void executeWithRetry(
            Runnable action
    ) {

        int attempts = 0;

        while (attempts < 3) {

            try {

                action.run();

                return;

            } catch (RuntimeException ex) {

                attempts++;

                System.out.println(
                        "Retry attempt: "
                                + attempts
                );

                if (attempts >= 3) {
                    throw ex;
                }
            }
        }
    }
}