package com.piotri.devicetracker.entity;

import com.piotri.devicetracker.dto.DeviceStateDto;

public enum DeviceState {
    AVAILABLE,
    IN_USE,
    INACTIVE,
    DELETED;

    public static DeviceState of(DeviceStateDto state) {
        return switch (state) {
            case AVAILABLE -> AVAILABLE;
            case IN_USE -> IN_USE;
            default -> INACTIVE;
        };
    }
}
