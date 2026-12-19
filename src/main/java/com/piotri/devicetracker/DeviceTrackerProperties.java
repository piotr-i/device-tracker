package com.piotri.devicetracker;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

@ConfigurationProperties(prefix = "device-tracker")
public record DeviceTrackerProperties(
        @DefaultValue("10") int listLimit
) {
}
