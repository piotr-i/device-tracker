package com.piotri.devicetracker.repository;

import com.piotri.devicetracker.PersistanceConfiguration;
import com.piotri.devicetracker.DbTest;
import com.piotri.devicetracker.entity.Brand;
import com.piotri.devicetracker.entity.Device;
import com.piotri.devicetracker.entity.DeviceState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.context.annotation.Import;

import static org.assertj.core.api.Assertions.assertThat;

@DbTest
public class TestDeviceSpecifications {

    @Autowired
    private DeviceRepository deviceRepository;

    @Autowired
    private TestEntityManager entityManager;

    private Brand apple;
    private Brand samsung;

    private Device availableSDevice;
    private Device deletedSDevice;
    private Device inactiveADevice;

    @BeforeEach
    void setup() {
        apple = entityManager.persist(new Brand(null, "Apple", null, null));
        samsung = entityManager.persist(new Brand(null, "Samsung", null, null));

        availableSDevice = entityManager.persist(new Device(null, samsung, "availableSDevice", DeviceState.AVAILABLE, null, null, null, null));
        deletedSDevice = entityManager.persist(new Device(null, samsung, "deletedSDevice", DeviceState.DELETED, null, null, null, null));
        inactiveADevice = entityManager.persist(new Device(null, apple, "inactiveADevice", DeviceState.INACTIVE, null, null, null, null));

        entityManager.flush();
        entityManager.clear();
    }

    @Test
    void testIsNotDeletedSucceeds() {
        var resultNotDeleted = deviceRepository.findAll(DeviceSpecifications.isNotDeleted());
        assertThat(resultNotDeleted).extracting(Device::getId)
                .containsExactlyInAnyOrder(availableSDevice.getId(), inactiveADevice.getId());
    }

    @Test
    void testHasStateSucceeds() {
        var resultAvailable = deviceRepository.findAll(DeviceSpecifications.hasState(DeviceState.AVAILABLE));
        assertThat(resultAvailable).extracting(Device::getId)
                .containsExactly(availableSDevice.getId());

        var resultAll = deviceRepository.findAll(DeviceSpecifications.hasState(null));
        assertThat(resultAll).extracting(Device::getId)
                .containsExactlyInAnyOrder(availableSDevice.getId(), inactiveADevice.getId(), deletedSDevice.getId());
    }

    @Test
    void testHasBrandSucceeds() {
        var resultSamsung = deviceRepository.findAll(DeviceSpecifications.hasBrand(samsung.getId()));
        assertThat(resultSamsung).extracting(Device::getId)
                .containsExactlyInAnyOrder(availableSDevice.getId(), deletedSDevice.getId());

        var resultAll = deviceRepository.findAll(DeviceSpecifications.hasBrand(null));
        assertThat(resultAll).extracting(Device::getId)
                .containsExactlyInAnyOrder(availableSDevice.getId(), inactiveADevice.getId(), deletedSDevice.getId());
    }
}
