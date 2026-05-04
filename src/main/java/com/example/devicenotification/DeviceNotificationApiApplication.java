package com.example.devicenotification;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling   // Required for @Scheduled to work in DeviceConfigScheduler
public class DeviceNotificationApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(DeviceNotificationApiApplication.class, args);
    }
}
