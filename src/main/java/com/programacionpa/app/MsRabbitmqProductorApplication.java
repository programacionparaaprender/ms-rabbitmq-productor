package com.programacionpa.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class MsRabbitmqProductorApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsRabbitmqProductorApplication.class, args);
    }
}
