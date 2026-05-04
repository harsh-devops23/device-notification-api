-- ─────────────────────────────────────────────────────
-- Devices Sample Data
-- Some devices have config_changed = TRUE (will trigger notifications)
-- Some have config_changed = FALSE (no notification)
-- ─────────────────────────────────────────────────────

INSERT INTO devices (device_ip, device_details, config_changed) VALUES ('192.168.1.1', 'Router - Main Gateway - Building A', TRUE);
INSERT INTO devices (device_ip, device_details, config_changed) VALUES ('192.168.1.2', 'Switch - Floor 2 - Building A', FALSE);
INSERT INTO devices (device_ip, device_details, config_changed) VALUES ('192.168.1.3', 'Firewall - Core Network Security', TRUE);
INSERT INTO devices (device_ip, device_details, config_changed) VALUES ('192.168.1.4', 'Access Point - Lobby - Reception', FALSE);
INSERT INTO devices (device_ip, device_details, config_changed) VALUES ('192.168.1.5', 'Server - Primary Database Node', TRUE);
INSERT INTO devices (device_ip, device_details, config_changed) VALUES ('192.168.1.6', 'Load Balancer - Web Tier', FALSE);
INSERT INTO devices (device_ip, device_details, config_changed) VALUES ('192.168.1.7', 'VPN Gateway - Remote Access', TRUE);
INSERT INTO devices (device_ip, device_details, config_changed) VALUES ('192.168.1.8', 'Printer - HR Department', FALSE);
