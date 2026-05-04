package com.example.devicenotification.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "devices")
@Data
public class Device {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "device_ip", nullable = false, unique = true)
    private String deviceIp;

    @Column(name = "device_details")
    private String deviceDetails;

    // This is the boolean flag that batch jobs set to TRUE
    // when a configuration change happens
    @Column(name = "config_changed", nullable = false)
    private Boolean configChanged = false;
}
