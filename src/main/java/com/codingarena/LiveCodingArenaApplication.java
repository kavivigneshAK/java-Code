package com.codingarena; // <-- CORRECT ROOT PACKAGE

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync // Enables the @Async annotation used in CodeExecutionService
public class LiveCodingArenaApplication {

    public static void main(String[] args) {
        SpringApplication.run(LiveCodingArenaApplication.class, args);
    }
}
