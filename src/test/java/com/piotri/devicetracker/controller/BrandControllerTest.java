package com.piotri.devicetracker.controller;

import com.piotri.devicetracker.dto.BrandDto;
import com.piotri.devicetracker.fixture.BrandFixtures;
import com.piotri.devicetracker.service.BrandService;
import com.piotri.devicetracker.exception.DomainEntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BrandController.class)
public class BrandControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BrandService brandService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGetListReturnsResult() throws Exception {
        List<BrandDto> brands = List.of(BrandFixtures.BRAND_DTO_1, BrandFixtures.BRAND_DTO_2);
        when(brandService.getList()).thenReturn(brands);

        mockMvc.perform(get("/v1/brands").with(csrf()).with(jwt()))
            .andExpect(status().isOk())
            .andExpect(content().json(objectMapper.writeValueAsString(brands)));
    }

    @Test
    void testGetListFailsWhenNoAuthToken() throws Exception {
        mockMvc.perform(get("/v1/brands").with(csrf()))
            .andExpect(status().isUnauthorized());
    }

    @Test
    void testGetBrandByIdReturnsResult() throws Exception {
        when(brandService.getBrand(BrandFixtures.BRAND_ID_1)).thenReturn(BrandFixtures.BRAND_DTO_1);

        mockMvc.perform(get("/v1/brands/{brandId}", BrandFixtures.BRAND_ID_1)
            .with(csrf())
            .with(jwt()))
            .andExpect(status().isOk())
            .andExpect(content().json(objectMapper.writeValueAsString(BrandFixtures.BRAND_DTO_1)));
    }

    @Test
    void testGetBrandByIdFailsWhenNoAuthToken() throws Exception {
        mockMvc.perform(get("/v1/brands/{brandId}", BrandFixtures.BRAND_ID_1)
            .with(csrf()))
            .andExpect(status().isUnauthorized());
    }

    @Test
    void testGetBrandByIdDoesNotFind() throws Exception {
        when(brandService.getBrand(BrandFixtures.BRAND_ID_1)).thenThrow(
            new DomainEntityNotFoundException("Brand not found")
        );

        mockMvc.perform(get("/v1/brands/{brandId}", BrandFixtures.BRAND_ID_1)
            .with(csrf())
            .with(jwt()))
            .andExpect(status().isNotFound());
    }
}
