package com.piotri.devicetracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record DeviceCreateRequestDto(
        @NotBlank(message = "Name is required")
        @Size(min = 3, max = 100, message = "Name must be between 3 and 100 characters")
        String name,
        @NotNull(message = "Brand ID is required")
        UUID brandId,
        @NotNull(message = "State is required")
        DeviceStateDto state
) {}
