package com.piotri.devicetracker.dto.mapper;

import com.piotri.devicetracker.dto.BrandDto;
import com.piotri.devicetracker.entity.BrandView;

public class BrandMapper {
    public static <T extends BrandView> BrandDto entityToBrandDto(T brand) {
        return new BrandDto(
                brand.getId(),
                brand.getName()
        );
    }
}
