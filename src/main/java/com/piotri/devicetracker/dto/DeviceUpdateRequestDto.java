package com.piotri.devicetracker.dto;

import jakarta.validation.constraints.Size;

import java.util.UUID;

public record DeviceUpdateRequestDto(
        @Size(min = 3, max = 100, message = "Name must be between 3 and 100 characters")
        String name,
        UUID brandId,
        DeviceStateDto state
) {
}
