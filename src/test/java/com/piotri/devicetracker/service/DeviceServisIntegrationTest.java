package com.piotri.devicetracker.service;

import com.piotri.devicetracker.IntegrationTest;
import com.piotri.devicetracker.dto.*;
import com.piotri.devicetracker.entity.Brand;
import com.piotri.devicetracker.entity.Device;
import com.piotri.devicetracker.entity.DeviceState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import static org.assertj.core.api.Assertions.assertThat;

@IntegrationTest
public class DeviceServisIntegrationTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private DeviceService deviceService;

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
    void testGetListFiltersAll() {
        DeviceFilterDto filter = new DeviceFilterDto(null, null);
        CursorRequestDto cursor = new CursorRequestDto(null);

        CursorListDto<DeviceDto> result = deviceService.getList(filter, cursor, 10);

        assertThat(result.items()).extracting(DeviceDto::id)
                .containsExactlyInAnyOrder(availableSDevice.getId(), inactiveADevice.getId());
    }

    @Test
    void testGetListFiltersByBrand() {
        DeviceFilterDto filter = new DeviceFilterDto(samsung.getId(), null);
        CursorRequestDto cursor = new CursorRequestDto(null);

        CursorListDto<DeviceDto> result = deviceService.getList(filter, cursor, 10);

        assertThat(result.items()).extracting(DeviceDto::id)
                .containsExactlyInAnyOrder(availableSDevice.getId());
    }

    @Test
    void testGetListFiltersByState() {
        DeviceFilterDto filter = new DeviceFilterDto(null, DeviceStateDto.INACTIVE);
        CursorRequestDto cursor = new CursorRequestDto(null);

        CursorListDto<DeviceDto> result = deviceService.getList(filter, cursor, 10);

        assertThat(result.items()).extracting(DeviceDto::id)
                .containsExactlyInAnyOrder(inactiveADevice.getId());
    }
}
