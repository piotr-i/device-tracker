package com.piotri.devicetracker.dto;

import com.piotri.devicetracker.entity.DeviceState;

public enum DeviceStateDto {
    AVAILABLE,
    IN_USE,
    INACTIVE;

    public static DeviceStateDto of(DeviceState state) {
        return switch (state) {
            case AVAILABLE -> AVAILABLE;
            case IN_USE -> IN_USE;
            default -> INACTIVE;
        };
    }
}
