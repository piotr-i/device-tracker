package com.piotri.devicetracker.controller;

import com.piotri.devicetracker.dto.DeviceCreatedDto;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/devices")
public class DeviceController {

    @PostMapping
    public DeviceCreatedDto create() {
        throw new UnsupportedOperationException("Not supported");
    }
}
