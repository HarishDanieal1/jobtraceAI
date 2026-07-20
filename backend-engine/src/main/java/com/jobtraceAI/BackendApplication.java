package com.jobtraceAI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BackendApplication {
    public static void main(String[] args) {
        // Starts the engine, reads application.yml, and binds to port 8080
        SpringApplication.run(BackendApplication.class, args);
    }
}