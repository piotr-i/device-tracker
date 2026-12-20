package com.piotri.devicetracker.repository;

import com.piotri.devicetracker.entity.Device;
import com.piotri.devicetracker.entity.DeviceProjection;
import com.piotri.devicetracker.entity.DeviceState;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;
import java.util.UUID;

public interface DeviceRepository
        extends JpaRepository<Device, UUID>, JpaSpecificationExecutor<Device> {

    public Optional<DeviceProjection> findByIdAndStateNot(UUID id, DeviceState state);
}
