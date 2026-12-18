package com.piotri.devicetracker.repository;

import com.piotri.devicetracker.entity.Brand;
import org.springframework.data.repository.Repository;

import java.util.Optional;
import java.util.UUID;
import java.util.stream.Stream;

public interface BrandRepository extends Repository<Brand, UUID> {

    public Stream<Brand> findAll();

    public Optional<Brand> findById(UUID id);
}
