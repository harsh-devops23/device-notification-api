package com.example.devicenotification.repository;

import com.example.devicenotification.entity.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DeviceRepository extends JpaRepository<Device, Long> {

    // Fetch only devices where config_changed flag is TRUE
    List<Device> findByConfigChangedTrue();

    // Fetch all devices where config_changed = FALSE (unchanged)
    List<Device> findByConfigChangedFalse();
}
