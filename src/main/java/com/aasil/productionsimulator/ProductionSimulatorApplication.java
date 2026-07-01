package com.aasil.productionsimulator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ProductionSimulatorApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductionSimulatorApplication.class, args);
    }

}
