package com.scaler.BookMyShow.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Turns on @Scheduled jobs (SeatReleaseJob) only when
 * bookmyshow.jobs.enabled=true. The scheduler's thread keeps the JVM
 * running, so with it on, the CommandLineRunner demo would never exit.
 */
@Configuration
@EnableScheduling
@ConditionalOnProperty(name = "bookmyshow.jobs.enabled", havingValue = "true")
public class SchedulingConfig {
}
