package com.piotri.devicetracker.domain;

import com.piotri.devicetracker.entity.Brand;
import com.piotri.devicetracker.entity.Device;
import com.piotri.devicetracker.entity.DeviceState;
import com.piotri.devicetracker.exception.DomainRuleViolationException;
import com.piotri.devicetracker.fixture.BrandFixtures;
import com.piotri.devicetracker.fixture.DeviceFixtures;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class TestDeviceRules {

    private Device getDevice(Brand brand, String name, DeviceState state) {
        return new Device(
                DeviceFixtures.DEVICE_ID_1, brand, name, state,
                null, null, null,null
        );
    }

    @ParameterizedTest()
    @MethodSource("dataForTestWhetherCanBeDeleted")
    void testWhetherCanBeDeleted(DeviceState state, boolean expected) {
        boolean result = getDevice(BrandFixtures.BRAND_ENTITY_1, DeviceFixtures.DEVICE_NAME_1, state)
                        .canBeDeleted();

        assertThat(result).isEqualTo(expected);
    }

    static Stream<Arguments> dataForTestWhetherCanBeDeleted() {
        return Stream.of(
                Arguments.of(DeviceState.AVAILABLE, true),
                Arguments.of(DeviceState.IN_USE, false),
                Arguments.of(DeviceState.INACTIVE, true),
                Arguments.of(DeviceState.DELETED, false)
        );
    }

    @ParameterizedTest()
    @MethodSource("dataForTestWhetherCanBeUpdated")
    void testWhetherCanBeUpdated(DeviceState state, boolean expected) {
        boolean result = getDevice(BrandFixtures.BRAND_ENTITY_1, DeviceFixtures.DEVICE_NAME_1, state)
                .canBeDeleted();

        assertThat(result).isEqualTo(expected);
    }

    static Stream<Arguments> dataForTestWhetherCanBeUpdated() {
        return Stream.of(
                Arguments.of(DeviceState.AVAILABLE, true),
                Arguments.of(DeviceState.IN_USE, false),
                Arguments.of(DeviceState.INACTIVE, true),
                Arguments.of(DeviceState.DELETED, false)
        );
    }

    @ParameterizedTest()
    @EnumSource(value = DeviceState.class, names = {"AVAILABLE", "INACTIVE"})
    void testMarkDeletedSucceeds(DeviceState state) throws DomainRuleViolationException {
        Device device = getDevice(BrandFixtures.BRAND_ENTITY_1, DeviceFixtures.DEVICE_NAME_1, state);
        DeviceState initialState = device.getState();

        device.markDeleted();

        assertThat(device.getState()).isNotEqualTo(initialState);
        assertThat(device.getState()).isEqualTo(DeviceState.DELETED);
    }


    @ParameterizedTest()
    @EnumSource(value = DeviceState.class, names = {"IN_USE", "DELETED"})
    void testMarkDeletedFails(DeviceState state) {
        Device device = getDevice(BrandFixtures.BRAND_ENTITY_1, DeviceFixtures.DEVICE_NAME_1, state);
        DeviceState initialState = device.getState();

        assertThatThrownBy(() -> device.markDeleted())
            .isInstanceOf(DomainRuleViolationException.class);
        assertThat(device.getState()).isEqualTo(initialState);
    }

    @ParameterizedTest()
    @EnumSource(value = DeviceState.class, names = {"AVAILABLE", "INACTIVE"})
    void testUpdateSucceeds(DeviceState state) throws DomainRuleViolationException {
        Device device = getDevice(BrandFixtures.BRAND_ENTITY_1, DeviceFixtures.DEVICE_NAME_1, state);

        assertThat(device.getBrand()).isNotEqualTo(BrandFixtures.BRAND_ENTITY_2);
        device.updateBrand(BrandFixtures.BRAND_ENTITY_2);
        assertThat(device.getBrand()).isEqualTo(BrandFixtures.BRAND_ENTITY_2);

        assertThat(device.getName()).isNotEqualTo(DeviceFixtures.DEVICE_NAME_2);
        device.updateName(DeviceFixtures.DEVICE_NAME_2);
        assertThat(device.getName()).isEqualTo(DeviceFixtures.DEVICE_NAME_2);

        assertThat(device.getState()).isNotEqualTo(DeviceState.IN_USE);
        device.updateState(DeviceState.IN_USE);
        assertThat(device.getState()).isEqualTo(DeviceState.IN_USE);
    }

    @Test
    void testUpdateStateSucceedsWhenInUse() throws DomainRuleViolationException {
        Device device = getDevice(BrandFixtures.BRAND_ENTITY_1, DeviceFixtures.DEVICE_NAME_1, DeviceState.IN_USE);

        assertThat(device.getState()).isEqualTo(DeviceState.IN_USE);
        device.updateState(DeviceState.AVAILABLE);
        assertThat(device.getState()).isEqualTo(DeviceState.AVAILABLE);
    }

    @Test
    void testUpdateFailsWhenInUse() {
        Device device = getDevice(BrandFixtures.BRAND_ENTITY_1, DeviceFixtures.DEVICE_NAME_1, DeviceState.IN_USE);
        Brand initialBrand = device.getBrand();
        String initialName = device.getName();

        assertThat(initialBrand).isNotEqualTo(BrandFixtures.BRAND_ENTITY_2);
        assertThatThrownBy(() -> device.updateBrand(BrandFixtures.BRAND_ENTITY_2))
                .isInstanceOf(DomainRuleViolationException.class);
        assertThat(device.getBrand()).isEqualTo(initialBrand);

        assertThat(initialName).isNotEqualTo(DeviceFixtures.DEVICE_NAME_2);
        assertThatThrownBy(() -> device.updateName(DeviceFixtures.DEVICE_NAME_2))
                .isInstanceOf(DomainRuleViolationException.class);
        assertThat(device.getName()).isEqualTo(initialName);
    }

    @Test
    void testUpdateFailsWhenDeleted() {
        Device device = getDevice(BrandFixtures.BRAND_ENTITY_1, DeviceFixtures.DEVICE_NAME_1, DeviceState.DELETED);
        DeviceState initialState = device.getState();
        Brand initialBrand = device.getBrand();
        String initialName = device.getName();

        assertThat(initialState).isNotEqualTo(DeviceState.AVAILABLE);
        assertThatThrownBy(() -> device.updateState(DeviceState.AVAILABLE))
                .isInstanceOf(DomainRuleViolationException.class);
        assertThat(device.getState()).isEqualTo(initialState);

        assertThat(initialBrand).isNotEqualTo(BrandFixtures.BRAND_ENTITY_2);
        assertThatThrownBy(() -> device.updateBrand(BrandFixtures.BRAND_ENTITY_2))
                .isInstanceOf(DomainRuleViolationException.class);
        assertThat(device.getBrand()).isEqualTo(initialBrand);

        assertThat(initialName).isNotEqualTo(DeviceFixtures.DEVICE_NAME_2);
        assertThatThrownBy(() -> device.updateName(DeviceFixtures.DEVICE_NAME_2))
                .isInstanceOf(DomainRuleViolationException.class);
        assertThat(device.getName()).isEqualTo(initialName);
    }

    @ParameterizedTest()
    @EnumSource(value = DeviceState.class, names = {"AVAILABLE", "INACTIVE"})
    void testUpdateStateFailsWhenForcingDeleted(DeviceState state) {
        Device device = getDevice(BrandFixtures.BRAND_ENTITY_1, DeviceFixtures.DEVICE_NAME_1, state);
        DeviceState initialState = device.getState();

        assertThat(initialState).isNotEqualTo(DeviceState.DELETED);
        assertThatThrownBy(() -> device.updateState(DeviceState.DELETED))
                .isInstanceOf(DomainRuleViolationException.class);
        assertThat(device.getState()).isEqualTo(initialState);
    }
}
