package com.example.devicenotification.controller;

import com.example.devicenotification.entity.Device;
import com.example.devicenotification.model.ApiResponse;
import com.example.devicenotification.model.NotificationPayload;
import com.example.devicenotification.service.DeviceNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/devices")
public class DeviceController {

    @Autowired
    private DeviceNotificationService notificationService;

    // ─────────────────────────────────────────────────────────────
    // MAIN ENDPOINT — Assignment Q2
    // Checks for devices where config_changed = TRUE
    // Sends notification JSON and resets the flag
    // GET /api/devices/deviceConfigNotification
    // ─────────────────────────────────────────────────────────────
    @GetMapping("/deviceConfigNotification")
    public ResponseEntity<ApiResponse<?>> deviceConfigNotification() {

        try {
            List<NotificationPayload> notifications = notificationService.deviceConfigNotification();

            if (notifications.isEmpty()) {
                return ResponseEntity.ok(
                        new ApiResponse<>(
                                "OK",
                                "No configuration changes detected. All devices are stable.",
                                null
                        )
                );
            }

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            "NOTIFICATIONS_TRIGGERED",
                            notifications.size() + " device(s) had configuration changes. Notifications sent successfully.",
                            notifications
                    )
            );

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    new ApiResponse<>("ERROR", "Something went wrong: " + e.getMessage(), null)
            );
        }
    }

    // ─────────────────────────────────────────────────────────────
    // View all devices and their current config_changed status
    // GET /api/devices/all
    // ─────────────────────────────────────────────────────────────
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<Device>>> getAllDevices() {

        List<Device> devices = notificationService.getAllDevices();
        return ResponseEntity.ok(
                new ApiResponse<>(
                        "SUCCESS",
                        "Fetched " + devices.size() + " device(s) successfully.",
                        devices
                )
        );
    }

    // ─────────────────────────────────────────────────────────────
    // Simulate a batch job triggering a config change on a device
    // In real life, this is done by an external batch process
    // PUT /api/devices/{id}/simulateBatchChange
    // ─────────────────────────────────────────────────────────────
    @PutMapping("/{id}/simulateBatchChange")
    public ResponseEntity<ApiResponse<Device>> simulateBatchChange(@PathVariable Long id) {

        try {
            Device updatedDevice = notificationService.simulateBatchJobChange(id);
            return ResponseEntity.ok(
                    new ApiResponse<>(
                            "SUCCESS",
                            "Batch job simulation done. config_changed set to TRUE for device ID: " + id
                                    + ". Now call /deviceConfigNotification to trigger the alert.",
                            updatedDevice
                    )
            );

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ApiResponse<>("ERROR", e.getMessage(), null)
            );
        }
    }
}
