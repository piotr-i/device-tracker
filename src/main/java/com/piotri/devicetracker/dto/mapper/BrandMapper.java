package com.piotri.devicetracker.dto.mapper;

import com.piotri.devicetracker.dto.BrandDto;
import com.piotri.devicetracker.entity.Brand;

public class BrandMapper {
    static public BrandDto entityToBrandDto(Brand brand) {
        return new BrandDto(
                brand.getId(),
                brand.getName()
        );
    }
}
