package com.example.devicenotification.model;

import lombok.Data;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Data
public class NotificationPayload {

    private Long deviceId;
    private String deviceIp;
    private String deviceDetails;
    private String notificationType;
    private String message;
    private String triggeredAt;
    private String triggeredBy;

    // Constructor used when scheduler auto-detects the change
    public NotificationPayload(Long deviceId, String deviceIp, String deviceDetails, String triggeredBy) {
        this.deviceId       = deviceId;
        this.deviceIp       = deviceIp;
        this.deviceDetails  = deviceDetails;
        this.notificationType = "CONFIG_CHANGE_ALERT";
        this.message        = "Configuration change detected on device [" + deviceIp + "] — immediate review recommended.";
        this.triggeredAt    = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.triggeredBy    = triggeredBy;
    }
}
