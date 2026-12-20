package com.piotri.devicetracker.service;

import com.piotri.devicetracker.dto.*;
import com.piotri.devicetracker.dto.mapper.DeviceMapper;
import com.piotri.devicetracker.entity.Brand;
import com.piotri.devicetracker.entity.Device;
import com.piotri.devicetracker.entity.DeviceProjection;
import com.piotri.devicetracker.entity.DeviceState;
import com.piotri.devicetracker.exception.DomainDependencyMissing;
import com.piotri.devicetracker.exception.DomainRuleViolationException;
import com.piotri.devicetracker.repository.BrandRepository;
import com.piotri.devicetracker.repository.DeviceRepository;
import com.piotri.devicetracker.repository.DeviceSpecifications;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.ScrollPosition;
import org.springframework.data.jpa.domain.PredicateSpecification;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class DeviceService {

    private final DeviceRepository deviceRepository;

    private final BrandRepository brandRepository;

    public DeviceService(DeviceRepository deviceRepository, BrandRepository brandRepository) {
        this.deviceRepository = deviceRepository;
        this.brandRepository = brandRepository;
    }

    public CursorListDto<DeviceDto> getList(DeviceFilterDto filter, CursorRequestDto cursor, int limit) {
        PredicateSpecification<Device> specification = PredicateSpecification.allOf(
                DeviceSpecifications.isNotDeleted(),
                DeviceSpecifications.hasBrand(
                        filter.brandId()
                ),
                DeviceSpecifications.hasState(
                        filter.state() != null ? DeviceState.of(filter.state()) : null
                )
        );

        ScrollPosition scrollPosition = DeviceMapper.cursorRequestDtoToScrollPosition(cursor);

        return DeviceMapper.windowToCursorList(
                deviceRepository.findBy(specification,
                        query -> query
                                .as(DeviceProjection.class)
                                .limit(limit)
                                .scroll(scrollPosition))
        );
    }

    @Transactional
    public DeviceDto createDevice(DeviceCreateRequestDto deviceDto) throws DomainDependencyMissing {
        Brand brand = brandRepository.findById(deviceDto.brandId())
                .orElseThrow(() -> new DomainDependencyMissing("Missing brand selected by ID"));

        Device device = new Device(
                null,
                brand,
                deviceDto.name(),
                DeviceState.of(deviceDto.state()),
                null,
                null,
                null,
                null);

        deviceRepository.save(device);

        return DeviceMapper.entityToDeviceDto(device);
    }

    @Transactional
    public DeviceDto updateDevice(UUID id, DeviceUpdateRequestDto deviceDto)
            throws DomainDependencyMissing, DomainRuleViolationException {
        Device device = deviceRepository.findById(id)
                .orElseThrow(() -> new DomainDependencyMissing("Missing device selected by ID"));

        if (deviceDto.name() != null) {
            device.updateName(deviceDto.name());
        }
        if (deviceDto.state() != null) {
            device.updateState(DeviceState.of(deviceDto.state()));
        }
        if (deviceDto.brandId() != null && !deviceDto.brandId().equals(device.getBrand().getId())) {
            Brand newBrand = brandRepository.findById(deviceDto.brandId())
                    .orElseThrow(() -> new DomainDependencyMissing("Missing brand selected by ID"));
            device.updateBrand(newBrand);
        }

        deviceRepository.save(device);

        return DeviceMapper.entityToDeviceDto(device);
    }
}
