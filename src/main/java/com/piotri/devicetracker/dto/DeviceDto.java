package com.piotri.devicetracker.dto;

import java.time.Instant;
import java.util.UUID;

public record DeviceDto(
        UUID id,
        String name,
        BrandDto brand,
        DeviceStateDto state,
        Instant createdAt
) {
}
