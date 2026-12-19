package com.piotri.devicetracker.fixture;

import com.piotri.devicetracker.dto.DeviceDto;
import com.piotri.devicetracker.dto.DeviceStateDto;

import java.util.UUID;

public interface DeviceFixtures {
    UUID DEVICE_ID_1 = UUID.randomUUID();
    UUID DEVICE_ID_2 = UUID.randomUUID();

    String DEVICE_NAME_1 = "Library tablet AB-1855";
    String DEVICE_NAME_2 = "POS card reader BG/123/--";

    DeviceDto DEVICE_DTO_1 = new DeviceDto(DEVICE_ID_1, DEVICE_NAME_1, BrandFixtures.BRAND_DTO_1, DeviceStateDto.IN_USE, null);
    DeviceDto DEVICE_DTO_2 = new DeviceDto(DEVICE_ID_2, DEVICE_NAME_2, BrandFixtures.BRAND_DTO_2, DeviceStateDto.AVAILABLE, null);
}
