package com.piotri.devicetracker.controller;

import com.piotri.devicetracker.DeviceTrackerProperties;
import com.piotri.devicetracker.dto.*;
import com.piotri.devicetracker.fixture.DeviceFixtures;
import com.piotri.devicetracker.service.DeviceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DeviceController.class)
@EnableConfigurationProperties(DeviceTrackerProperties.class)
public class DeviceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DeviceService deviceService;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    void testCreate() throws Exception {
        mockMvc.perform(post("/v1/devices"))
                .andExpect(status().is(HttpStatus.UNPROCESSABLE_CONTENT.value()));
    }

    @Test
    void testGetListReturnsResult() throws Exception {
        DeviceFilterDto filter = new DeviceFilterDto(null, null);
        CursorRequestDto cursorRequest = new CursorRequestDto(null);
        CursorListDto<DeviceDto> devices = new CursorListDto<>(
                List.of(DeviceFixtures.DEVICE_DTO_1, DeviceFixtures.DEVICE_DTO_2),
                new CursorListDto.PageState(2, false, null)
        );
        when(deviceService.getList(filter, cursorRequest, 1)).thenReturn(devices);

        mockMvc.perform(get("/v1/devices"))
                .andExpect(status().is(HttpStatus.OK.value()))
                .andExpect(content().json(objectMapper.writeValueAsString(devices)));
    }

}
