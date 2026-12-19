package com.piotri.devicetracker.dto;

import java.util.UUID;

public record DeviceFilterDto(
        UUID brandId,
        DeviceStateDto state
) {
}
