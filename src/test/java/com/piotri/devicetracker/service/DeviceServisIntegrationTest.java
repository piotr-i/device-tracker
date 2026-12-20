package com.piotri.devicetracker.service;

import com.piotri.devicetracker.IntegrationTest;
import com.piotri.devicetracker.dto.*;
import com.piotri.devicetracker.entity.Brand;
import com.piotri.devicetracker.entity.Device;
import com.piotri.devicetracker.entity.DeviceState;
import com.piotri.devicetracker.exception.DomainDependencyMissingException;
import com.piotri.devicetracker.exception.DomainEntityNotFoundException;
import com.piotri.devicetracker.exception.DomainRuleViolationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import java.util.UUID;

import static org.assertj.core.api.Assertions.*;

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
    private Device inUseADevice;

    @BeforeEach
    void setup() {
        apple = entityManager.persist(new Brand(null, "Apple", null, null));
        samsung = entityManager.persist(new Brand(null, "Samsung", null, null));

        availableSDevice = entityManager.persist(new Device(null, samsung, "availableSDevice", DeviceState.AVAILABLE, null, null, null, null));
        deletedSDevice = entityManager.persist(new Device(null, samsung, "deletedSDevice", DeviceState.DELETED, null, null, null, null));
        inactiveADevice = entityManager.persist(new Device(null, apple, "inactiveADevice", DeviceState.INACTIVE, null, null, null, null));
        inUseADevice = entityManager.persist(new Device(null, apple, "inUseADevice", DeviceState.IN_USE, null, null, null, null));

        entityManager.flush();
        entityManager.clear();
    }

    @Test
    void testGetDeviceSucceeds() throws DomainEntityNotFoundException {
        DeviceDto device = deviceService.getDevice(availableSDevice.getId());
        assertThat(device.id()).isEqualTo(availableSDevice.getId());
    }

    @Test
    void testGetDeviceFailsOnDeleted() throws DomainEntityNotFoundException {
        assertThatThrownBy(() -> deviceService.getDevice(deletedSDevice.getId()))
            .isInstanceOf(DomainEntityNotFoundException.class);
    }

    @Test
    void testGetDeviceFailsOnIncorrectId() throws DomainEntityNotFoundException {
        assertThatThrownBy(() -> deviceService.getDevice(UUID.randomUUID()))
            .isInstanceOf(DomainEntityNotFoundException.class);
    }

    @Test
    void testCreateDeviceSucceeds() throws DomainDependencyMissingException {
        DeviceCreateRequestDto request = new DeviceCreateRequestDto(
                "Test",
                samsung.getId(),
                DeviceStateDto.AVAILABLE
                );

        DeviceDto result = deviceService.createDevice(request);

        assertThat(request.name()).isEqualTo(result.name());
        assertThat(request.brandId()).isEqualTo(result.brand().id());
        assertThat(request.state()).isEqualTo(result.state());
    }

    @Test
    void testCreateDeviceFailsWhenInvalidBrandId() {
        DeviceCreateRequestDto request = new DeviceCreateRequestDto(
                "Test",
                UUID.randomUUID(),
                DeviceStateDto.AVAILABLE
        );

        assertThatThrownBy(() -> deviceService.createDevice(request))
                .isInstanceOf(DomainDependencyMissingException.class);
    }

    @Test
    void testUpdateDeviceSucceedsWhenCompleteData()
            throws DomainEntityNotFoundException, DomainDependencyMissingException, DomainRuleViolationException {
        DeviceUpdateRequestDto request = new DeviceUpdateRequestDto(
                "Updated name",
                samsung.getId(),
                DeviceStateDto.AVAILABLE
                );

        DeviceDto result = deviceService.updateDevice(inactiveADevice.getId(), request);

        assertThat("Updated name").isEqualTo(result.name());
        assertThat(samsung.getId()).isEqualTo(result.brand().id());
        assertThat(DeviceStateDto.AVAILABLE).isEqualTo(result.state());
    }

    @Test
    void testUpdateDeviceSucceedsWhenPartialData()
            throws DomainEntityNotFoundException, DomainDependencyMissingException, DomainRuleViolationException {
        DeviceUpdateRequestDto request = new DeviceUpdateRequestDto(
                null,
                samsung.getId(),
                null
                );

        String initialName = inactiveADevice.getName();
        DeviceStateDto initialState = DeviceStateDto.of(inactiveADevice.getState());

        DeviceDto result = deviceService.updateDevice(inactiveADevice.getId(), request);

        assertThat(initialName).isEqualTo(result.name());
        assertThat(request.brandId()).isEqualTo(result.brand().id());
        assertThat(initialState).isEqualTo(result.state());
    }

    @Test
    void testUpdateDeviceTransitionsFromInUse()
            throws DomainEntityNotFoundException, DomainDependencyMissingException, DomainRuleViolationException {
        DeviceUpdateRequestDto request = new DeviceUpdateRequestDto(
                null,
                null,
                DeviceStateDto.AVAILABLE
                );

        String initialName = inUseADevice.getName();
        UUID initialBrandId = inUseADevice.getBrand().getId();

        DeviceDto result = deviceService.updateDevice(inUseADevice.getId(), request);

        assertThat(initialName).isEqualTo(result.name());
        assertThat(initialBrandId).isEqualTo(result.brand().id());
        assertThat(DeviceStateDto.AVAILABLE).isEqualTo(result.state());
    }

    @Test
    void testUpdateDeviceFailsWhenInvalidBrandId() {
        DeviceUpdateRequestDto request = new DeviceUpdateRequestDto(
                null,
                UUID.randomUUID(),
                null
        );

        assertThatThrownBy(() -> deviceService.updateDevice(inactiveADevice.getId(), request))
                .isInstanceOf(DomainDependencyMissingException.class);
    }

    @Test
    void testUpdateDeviceFailsWhenInUse() {
        DeviceUpdateRequestDto request = new DeviceUpdateRequestDto(
                "Updated name",
                samsung.getId(),
                DeviceStateDto.AVAILABLE
        );

        assertThatThrownBy(() -> deviceService.updateDevice(inUseADevice.getId(), request))
                .isInstanceOf(DomainRuleViolationException.class);
    }

    @Test
    void testUpdateDeviceFailsWhenStateDeleted() {
        DeviceUpdateRequestDto request = new DeviceUpdateRequestDto(
                "New name",
                null,
                null
        );

        assertThatThrownBy(() -> deviceService.updateDevice(deletedSDevice.getId(), request))
                .isInstanceOf(DomainEntityNotFoundException.class);
    }

    @Test
    void testDeleteDeviceSucceeds() {
        assertThatNoException()
                .isThrownBy(() -> deviceService.deleteDevice(inactiveADevice.getId()));
        assertThatThrownBy(() -> deviceService.getDevice(inactiveADevice.getId()))
                .isInstanceOf(DomainEntityNotFoundException.class);
    }

    @Test
    void testDeleteDeviceFailsWhenStateDeleted() {
        assertThatThrownBy(() -> deviceService.deleteDevice(deletedSDevice.getId()))
                .isInstanceOf(DomainEntityNotFoundException.class);
    }

    @Test
    void testGetListFiltersAll() {
        DeviceFilterDto filter = new DeviceFilterDto(null, null);
        CursorRequestDto cursor = new CursorRequestDto(null);

        CursorListDto<DeviceDto> result = deviceService.getList(filter, cursor, 10);

        assertThat(result.items()).extracting(DeviceDto::id)
                .containsExactlyInAnyOrder(
                        availableSDevice.getId(),
                        inactiveADevice.getId(),
                        inUseADevice.getId()
                );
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
