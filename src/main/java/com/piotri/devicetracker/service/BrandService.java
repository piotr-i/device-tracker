package com.piotri.devicetracker.service;

import com.piotri.devicetracker.dto.BrandDto;
import com.piotri.devicetracker.dto.mapper.BrandMapper;
import com.piotri.devicetracker.repository.BrandRepository;
import com.piotri.devicetracker.service.exception.DomainEntityNotFound;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class BrandService {

    private final BrandRepository brandRepository;

    public BrandService(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    public BrandDto getBrand(UUID id) throws DomainEntityNotFound {
        return BrandMapper.entityToBrandDto(
                brandRepository.findById(id)
                        .orElseThrow(() -> new DomainEntityNotFound("Brand not found"))
        );
    }

    public List<BrandDto> getList() {
        return brandRepository.findAll()
                .map(BrandMapper::entityToBrandDto)
                .toList();
    }
}
