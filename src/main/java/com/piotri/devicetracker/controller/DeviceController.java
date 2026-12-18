package com.piotri.devicetracker.controller;

import com.piotri.devicetracker.dto.DeviceCreatedDTO;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/devices")
public class DeviceController {

    @PostMapping
    public DeviceCreatedDTO create() {
        throw new UnsupportedOperationException("Not supported");
    }
}
