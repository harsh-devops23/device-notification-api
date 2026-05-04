package com.example.devicenotification.scheduler;

import com.example.devicenotification.model.NotificationPayload;
import com.example.devicenotification.service.DeviceNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
public class DeviceConfigScheduler {

    @Autowired
    private DeviceNotificationService notificationService;

    // ─────────────────────────────────────────────────────────────
    // Runs automatically every 30 seconds in the background
    // Checks for any device where config_changed = TRUE
    // If found, triggers notifications and resets the flag
    // ─────────────────────────────────────────────────────────────
    @Scheduled(fixedRate = 30000)
    public void runConfigChangeCheck() {

        String currentTime = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("[Scheduler] Running config change check at: " + currentTime);

        List<NotificationPayload> notifications = notificationService.checkAndNotify("SCHEDULER_AUTO");

        if (notifications.isEmpty()) {
            System.out.println("[Scheduler] No config changes found. All devices stable.");
        } else {
            System.out.println("[Scheduler] " + notifications.size() + " notification(s) triggered:");
            for (NotificationPayload payload : notifications) {
                System.out.println("   → Device IP : " + payload.getDeviceIp());
                System.out.println("   → Details   : " + payload.getDeviceDetails());
                System.out.println("   → Message   : " + payload.getMessage());
                System.out.println("   → Time      : " + payload.getTriggeredAt());
                System.out.println("   ─────────────────────────────────────────");
            }
        }

        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }
}
