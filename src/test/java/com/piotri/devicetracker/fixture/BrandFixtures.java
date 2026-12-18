package com.piotri.devicetracker.fixture;

import com.piotri.devicetracker.dto.BrandDto;
import com.piotri.devicetracker.entity.Brand;

import java.time.Instant;
import java.util.UUID;

public interface BrandFixtures {

    UUID BRAND_ID_1 = UUID.randomUUID();
    UUID BRAND_ID_2 = UUID.randomUUID();

    String BRAND_NAME_1 = "Apple";
    String BRAND_NAME_2 = "Samsung";

    Brand BRAND_ENTITY_1 = new Brand(BRAND_ID_1, BRAND_NAME_1, Instant.now(), "Test");
    Brand BRAND_ENTITY_2 = new Brand(BRAND_ID_2, BRAND_NAME_2, Instant.now(), "Test");

    BrandDto BRAND_DTO_1 = new BrandDto(
            BRAND_ID_1, BRAND_NAME_1
    );

    BrandDto BRAND_DTO_2 = new BrandDto(
            BRAND_ID_2, BRAND_NAME_2
    );
}
