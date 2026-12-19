package com.piotri.devicetracker.service;

import com.piotri.devicetracker.dto.*;
import com.piotri.devicetracker.dto.mapper.DeviceMapper;
import com.piotri.devicetracker.entity.Device;
import com.piotri.devicetracker.entity.DeviceProjection;
import com.piotri.devicetracker.entity.DeviceState;
import com.piotri.devicetracker.repository.DeviceRepository;
import com.piotri.devicetracker.repository.DeviceSpecifications;
import org.springframework.data.domain.ScrollPosition;
import org.springframework.data.jpa.domain.PredicateSpecification;
import org.springframework.stereotype.Service;

@Service
public class DeviceService {

    private final DeviceRepository deviceRepository;

    public DeviceService(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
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
}
