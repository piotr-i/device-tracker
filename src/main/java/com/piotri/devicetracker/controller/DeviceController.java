package com.piotri.devicetracker.controller;

import com.piotri.devicetracker.DeviceTrackerProperties;
import com.piotri.devicetracker.dto.*;
import com.piotri.devicetracker.service.DeviceService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/devices")
public class DeviceController {

    private final DeviceService deviceService;

    private final DeviceTrackerProperties deviceTrackerProperties;

    public DeviceController(DeviceService deviceService, DeviceTrackerProperties deviceTrackerProperties) {
        this.deviceService = deviceService;
        this.deviceTrackerProperties = deviceTrackerProperties;
    }

    @PostMapping
    public DeviceCreatedDto create() {
        throw new UnsupportedOperationException("Not supported");
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public CursorListDto getDevices(DeviceFilterDto filter, CursorRequestDto cursor) {
        return deviceService.getList(filter, cursor, deviceTrackerProperties.listLimit());
    }
}
