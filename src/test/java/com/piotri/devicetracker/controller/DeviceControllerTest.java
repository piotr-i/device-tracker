package com.piotri.devicetracker.controller;

import com.piotri.devicetracker.DeviceTrackerProperties;
import com.piotri.devicetracker.dto.*;
import com.piotri.devicetracker.fixture.DeviceFixtures;
import com.piotri.devicetracker.service.DeviceService;
import org.springframework.http.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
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

    @Autowired
    DeviceTrackerProperties deviceTrackerProperties;

    @Test
    void testCreate() throws Exception {
        mockMvc.perform(post("/v1/devices")
                .with(csrf())
                .with(jwt())
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                        """
                        {
                            "name": "random device",
                            "brandId": "01a21244-b578-7089-8014-1401dfd8fe2d",
                            "state": "AVAILABLE"
                        }
                        """
                )
            )
            .andExpect(status().isCreated());
    }

    @Test
    void testCreateFailsWhenNoAuthToken() throws Exception {
        mockMvc.perform(post("/v1/devices").with(csrf()))
            .andExpect(status().isUnauthorized());
    }

    @Test
    void testCreateFailsWhenInvalidData() throws Exception {
        mockMvc.perform(post("/v1/devices")
                .with(csrf())
                .with(jwt())
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                        """
                        {
                            "name": null,
                            "brandId": "01a21244-b578-7089-8014-1401dfd8fe2d",
                            "state": "AVAILABLE"
                        }
                        """
                )
            )
            .andExpect(status().isBadRequest());
    }

    @Test
    void testUpdate() throws Exception {
        mockMvc.perform(patch("/v1/devices/" + DeviceFixtures.DEVICE_ID_1)
                .with(csrf())
                .with(jwt())
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                        """
                        {
                            "name": "random device",
                            "brandId": "01a21244-b578-7089-8014-1401dfd8fe2d",
                            "state": "AVAILABLE"
                        }
                        """
                )
            )
            .andExpect(status().isOk());
    }

    @Test
    void testUpdateFailsWhenNoAuthToken() throws Exception {
        mockMvc.perform(patch("/v1/devices/" + DeviceFixtures.DEVICE_ID_1)
                .with(csrf()))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void testUpdateFailsWhenInvalidData() throws Exception {
        mockMvc.perform(patch("/v1/devices/" + DeviceFixtures.DEVICE_ID_1)
                .with(csrf())
                .with(jwt())
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                        """
                        {
                            "name": null,
                            "brandId": "01a21244-b578-7089-8014-1401dfd8fe2d",
                            "state": "DELETED"
                        }
                        """
                )
            )
            .andExpect(status().isBadRequest());
    }

    @Test
    void testGetById() throws Exception {
        mockMvc.perform(get("/v1/devices/" + DeviceFixtures.DEVICE_ID_1)
                .with(csrf())
                .with(jwt())
            )
            .andExpect(status().isOk());
    }

    @Test
    void testGetByIdFailsWhenNoAuthToken() throws Exception {
        mockMvc.perform(get("/v1/devices/" + DeviceFixtures.DEVICE_ID_1)
                .with(csrf()))
            .andExpect(status().isUnauthorized());
    }


    @Test
    void testGetListReturnsResult() throws Exception {
        DeviceFilterDto filter = new DeviceFilterDto(null, null);
        CursorRequestDto cursorRequest = new CursorRequestDto(null);
        CursorListDto<DeviceDto> devices = new CursorListDto<>(
            List.of(DeviceFixtures.DEVICE_DTO_1, DeviceFixtures.DEVICE_DTO_2),
            new CursorListDto.PageState(2, false, null)
        );
        when(deviceService.getList(filter, cursorRequest, deviceTrackerProperties.listLimit())).thenReturn(devices);

        mockMvc.perform(get("/v1/devices").with(csrf()).with(jwt()))
            .andExpect(status().isOk())
            .andExpect(content().json(objectMapper.writeValueAsString(devices)));
    }

    @Test
    void testGetListFailsWhenNoAuthToken() throws Exception {
        mockMvc.perform(get("/v1/devices").with(csrf()))
            .andExpect(status().isUnauthorized());
    }
}
