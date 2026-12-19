package com.piotri.devicetracker.entity;

import java.time.Instant;
import java.util.UUID;

public interface DeviceView {
    UUID getId();
    String getName();
    <T extends BrandView> T getBrand();
    DeviceState getState();
    Instant getCreatedAt();
}
