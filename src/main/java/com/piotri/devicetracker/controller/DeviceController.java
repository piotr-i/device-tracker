package com.piotri.devicetracker.controller;

import com.piotri.devicetracker.DeviceTrackerProperties;
import com.piotri.devicetracker.dto.*;
import com.piotri.devicetracker.exception.DomainDependencyMissingException;
import com.piotri.devicetracker.exception.DomainEntityNotFoundException;
import com.piotri.devicetracker.exception.DomainRuleViolationException;
import com.piotri.devicetracker.service.DeviceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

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
    @ResponseStatus(HttpStatus.CREATED)
    public DeviceDto create(@Valid @RequestBody DeviceCreateRequestDto deviceDto) throws DomainDependencyMissingException {
        return deviceService.createDevice(deviceDto);
    }

    @GetMapping("{deviceId}")
    @ResponseStatus(HttpStatus.OK)
    public DeviceDto getById(@PathVariable UUID deviceId) throws DomainEntityNotFoundException {
        return deviceService.getDevice(deviceId);
    }

    @DeleteMapping("{deviceId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID deviceId)
            throws DomainEntityNotFoundException, DomainRuleViolationException {
        deviceService.deleteDevice(deviceId);
    }

    @PatchMapping("{deviceId}")
    @ResponseStatus(HttpStatus.OK)
    public DeviceDto update(@PathVariable UUID deviceId, @Valid @RequestBody DeviceUpdateRequestDto deviceDto)
            throws DomainEntityNotFoundException, DomainDependencyMissingException, DomainRuleViolationException {
        return deviceService.updateDevice(deviceId, deviceDto);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public CursorListDto<DeviceDto> getDevices(DeviceFilterDto filter, CursorRequestDto cursor) {
        return deviceService.getList(filter, cursor, deviceTrackerProperties.listLimit());
    }
}
