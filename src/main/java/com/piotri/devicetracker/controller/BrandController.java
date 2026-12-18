package com.piotri.devicetracker.controller;

import com.piotri.devicetracker.dto.BrandDto;
import com.piotri.devicetracker.service.BrandService;
import com.piotri.devicetracker.entity.exception.DomainEntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/brands")
public class BrandController {

    private final BrandService brandService;

    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<BrandDto> getList() {
        return brandService.getList();
    }

    @GetMapping("{brandId}")
    @ResponseStatus(HttpStatus.OK)
    public BrandDto getById(@PathVariable UUID brandId) throws DomainEntityNotFoundException {
        return brandService.getBrand(brandId);
    }
}
