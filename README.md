# Device Config Notification API — Spring Boot + H2

A standalone Spring Boot project for Assignment Q2.
Triggers JSON notifications whenever a device's `config_changed` flag is set to TRUE by a batch job.

---

## Project Structure

```
device-notification-api/
├── src/main/java/com/example/devicenotification/
│   ├── DeviceNotificationApiApplication.java   ← Main entry point
│   │
│   ├── entity/
│   │   └── Device.java                         ← Maps to DEVICES table
│   │
│   ├── repository/
│   │   └── DeviceRepository.java               ← DB queries
│   │
│   ├── model/
│   │   ├── NotificationPayload.java            ← JSON notification structure
│   │   └── ApiResponse.java                    ← Standardized API response wrapper
│   │
│   ├── service/
│   │   └── DeviceNotificationService.java      ← Core business logic
│   │
│   ├── scheduler/
│   │   └── DeviceConfigScheduler.java          ← Auto-runs every 30 seconds
│   │
│   └── controller/
│       └── DeviceController.java               ← REST API endpoints
│
├── src/main/resources/
│   ├── application.properties                  ← H2 + scheduler config
│   └── data.sql                                ← Auto-loaded sample device data
│
└── pom.xml                                     ← All dependencies
```

---

## How the Flow Works

```
Batch Job sets config_changed = TRUE
            ↓
Either:
  [A] Scheduler detects it every 30 seconds automatically
  [B] API call to /deviceConfigNotification triggers it manually
            ↓
Service fetches all devices where config_changed = TRUE
            ↓
Builds NotificationPayload JSON for each device
            ↓
Resets config_changed = FALSE (so no duplicate alerts)
            ↓
Returns JSON notifications to caller / logs them to console
```

---

## How to Run

### Prerequisites
- Java 17
- Maven (or IntelliJ IDEA)

### IntelliJ (Recommended)
1. File → Open → select `device-notification-api` folder
2. Wait for Maven to finish loading dependencies
3. Open `DeviceNotificationApiApplication.java` → click ▶ Run

### Terminal
```bash
cd device-notification-api
mvn clean install
mvn spring-boot:run
```

App runs at: `http://localhost:8080`

---

## H2 Console — View Your Database

Open browser → `http://localhost:8080/h2-console`

| Field    | Value                    |
|----------|--------------------------|
| JDBC URL | `jdbc:h2:mem:devicedb`   |
| Username | `sa`                     |
| Password | *(leave blank)*          |

---

## API Endpoints

### 1. Main Assignment Endpoint — Trigger Notifications
```
GET http://localhost:8080/api/devices/deviceConfigNotification
```
Finds all devices with `config_changed = TRUE`, sends notifications, resets flag.

---

### 2. View All Devices
```
GET http://localhost:8080/api/devices/all
```
Shows all devices and their current `config_changed` status.

---

### 3. Simulate a Batch Job Change (for testing)
```
PUT http://localhost:8080/api/devices/{id}/simulateBatchChange
```
Sets `config_changed = TRUE` for a specific device.
Then call `/deviceConfigNotification` to trigger the alert for it.

**Full test flow:**
```
Step 1 → GET  /api/devices/all                        (see all devices)
Step 2 → PUT  /api/devices/2/simulateBatchChange      (batch job triggers flag)
Step 3 → GET  /api/devices/deviceConfigNotification   (notification fires)
Step 4 → GET  /api/devices/all                        (flag reset to FALSE)
```

---

## Sample Notification Response

```json
{
  "status": "NOTIFICATIONS_TRIGGERED",
  "message": "3 device(s) had configuration changes. Notifications sent successfully.",
  "timestamp": "2024-11-10 14:35:00",
  "data": [
    {
      "deviceId": 1,
      "deviceIp": "192.168.1.1",
      "deviceDetails": "Router - Main Gateway - Building A",
      "notificationType": "CONFIG_CHANGE_ALERT",
      "message": "Configuration change detected on device [192.168.1.1] — immediate review recommended.",
      "triggeredAt": "2024-11-10 14:35:00",
      "triggeredBy": "API_TRIGGER"
    }
  ]
}
```

---

## Dependencies

| Dependency                       | Purpose                          |
|----------------------------------|----------------------------------|
| spring-boot-starter-web          | REST Controllers                 |
| spring-boot-starter-data-jpa     | ORM / Database layer             |
| h2                               | In-memory DB, zero setup needed  |
| lombok                           | Auto getters/setters             |
| spring-boot-starter-validation   | Input validation                 |
| spring-boot-devtools             | Auto-restart on save             |
