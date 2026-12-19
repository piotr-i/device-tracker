package com.piotri.devicetracker.dto.mapper;

import com.piotri.devicetracker.dto.CursorListDto;
import com.piotri.devicetracker.dto.CursorRequestDto;
import com.piotri.devicetracker.dto.DeviceDto;
import com.piotri.devicetracker.dto.DeviceStateDto;
import com.piotri.devicetracker.entity.DeviceView;
import org.springframework.data.domain.KeysetScrollPosition;
import org.springframework.data.domain.ScrollPosition;
import org.springframework.data.domain.Window;

import java.util.Map;
import java.util.UUID;

public class DeviceMapper {

    public static <T extends DeviceView> DeviceDto entityToDeviceDto(T device) {
        return new DeviceDto(
                device.getId(),
                device.getName(),
                BrandMapper.entityToBrandDto(device.getBrand()),
                DeviceStateDto.of(device.getState()),
                device.getCreatedAt()
        );
    }

    public static <T extends DeviceView> CursorListDto<DeviceDto> windowToCursorList(Window<T> window) {
        KeysetScrollPosition lastPosition = window.hasNext() ? (KeysetScrollPosition) window.positionAt(window.size() - 1) : null;

        String nextCursor = lastPosition != null ? CursorMapper.encode(lastPosition.getKeys().get("id").toString()) : null;

        return new CursorListDto<>(
                window.map(DeviceMapper::entityToDeviceDto).getContent(),
            new CursorListDto.PageState(
                    window.size(),
                    window.hasNext(),
                    nextCursor
            )
        );
    }

    public static ScrollPosition cursorRequestDtoToScrollPosition(CursorRequestDto cursorRequest) {
        if (cursorRequest.cursor() == null || cursorRequest.cursor().isBlank()) {
            return ScrollPosition.keyset();
        }

        return ScrollPosition.forward(
                Map.<String, Object>of(
                        "id",
                        UUID.fromString(CursorMapper.decode(cursorRequest.cursor()))
                )
        );
    }
}
