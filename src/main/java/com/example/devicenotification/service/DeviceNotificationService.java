package com.example.devicenotification.service;

import com.example.devicenotification.entity.Device;
import com.example.devicenotification.model.NotificationPayload;
import com.example.devicenotification.repository.DeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DeviceNotificationService {

    @Autowired
    private DeviceRepository deviceRepository;

    // ─────────────────────────────────────────────────────────────
    // Called by the API endpoint manually
    // Finds all devices with config_changed = TRUE,
    // builds notification payloads and resets the flag after sending
    // ─────────────────────────────────────────────────────────────
    public List<NotificationPayload> deviceConfigNotification() {

        List<Device> changedDevices = deviceRepository.findByConfigChangedTrue();
        List<NotificationPayload> notifications = new ArrayList<>();

        if (changedDevices.isEmpty()) {
            return notifications; // Return empty list — no changes found
        }

        for (Device device : changedDevices) {

            // Build the notification JSON payload for this device
            NotificationPayload payload = new NotificationPayload(
                    device.getId(),
                    device.getDeviceIp(),
                    device.getDeviceDetails(),
                    "API_TRIGGER"
            );

            notifications.add(payload);

            // Reset the flag to FALSE so same device isn't notified again
            device.setConfigChanged(false);
            deviceRepository.save(device);

            System.out.println("[API] Notification sent for device: " + device.getDeviceIp());
        }

        return notifications;
    }

    // ─────────────────────────────────────────────────────────────
    // Called by the Scheduler automatically every 30 seconds
    // Same logic — just triggered internally, not via HTTP
    // ─────────────────────────────────────────────────────────────
    public List<NotificationPayload> checkAndNotify(String triggeredBy) {

        List<Device> changedDevices = deviceRepository.findByConfigChangedTrue();
        List<NotificationPayload> notifications = new ArrayList<>();

        for (Device device : changedDevices) {

            NotificationPayload payload = new NotificationPayload(
                    device.getId(),
                    device.getDeviceIp(),
                    device.getDeviceDetails(),
                    triggeredBy
            );

            notifications.add(payload);

            device.setConfigChanged(false);
            deviceRepository.save(device);
        }

        return notifications;
    }

    // ─────────────────────────────────────────────────────────────
    // Simulate a batch job setting config_changed = TRUE
    // In real systems this is done by external batch processes
    // This endpoint lets us test that flow manually
    // ─────────────────────────────────────────────────────────────
    public Device simulateBatchJobChange(Long deviceId) {

        Device device = deviceRepository.findById(deviceId)
                .orElseThrow(() -> new RuntimeException("Device not found with ID: " + deviceId));

        device.setConfigChanged(true);
        deviceRepository.save(device);

        System.out.println("[Batch Simulation] config_changed set to TRUE for device: " + device.getDeviceIp());
        return device;
    }

    // ─────────────────────────────────────────────────────────────
    // Fetch all devices — useful for checking current state
    // ─────────────────────────────────────────────────────────────
    public List<Device> getAllDevices() {
        return deviceRepository.findAll();
    }
}
