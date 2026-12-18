package com.piotri.devicetracker.service;

import com.piotri.devicetracker.dto.BrandDto;
import com.piotri.devicetracker.dto.mapper.BrandMapper;
import com.piotri.devicetracker.repository.BrandRepository;
import com.piotri.devicetracker.entity.exception.DomainEntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class BrandService {

    private final BrandRepository brandRepository;

    public BrandService(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    public BrandDto getBrand(UUID id) throws DomainEntityNotFoundException {
        return BrandMapper.entityToBrandDto(
                brandRepository.findById(id)
                        .orElseThrow(() -> new DomainEntityNotFoundException("Brand not found"))
        );
    }

    public List<BrandDto> getList() {
        return brandRepository.findAll()
                .map(BrandMapper::entityToBrandDto)
                .toList();
    }
}
