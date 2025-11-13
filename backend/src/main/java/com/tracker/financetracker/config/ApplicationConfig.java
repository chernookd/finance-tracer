package com.tracker.financetracker.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;

import java.time.Duration;

@ConfigurationProperties(prefix = "app", ignoreUnknownFields = false)
public record ApplicationConfig(
        @Bean
        Scheduler scheduler
) {
    public record Scheduler(Duration interval) {
    }
}
