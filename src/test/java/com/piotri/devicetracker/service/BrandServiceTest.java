package com.piotri.devicetracker.service;

import com.piotri.devicetracker.fixture.BrandFixtures;
import com.piotri.devicetracker.dto.BrandDto;
import com.piotri.devicetracker.repository.BrandRepository;
import com.piotri.devicetracker.entity.exception.DomainEntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BrandServiceTest {

    @Mock
    private BrandRepository brandRepository;

    @InjectMocks
    private BrandService brandService;

    @Test
    void testGetListReturnsResult() {
        when(brandRepository.findAll()).thenReturn(
                Stream.of(BrandFixtures.BRAND_ENTITY_1, BrandFixtures.BRAND_ENTITY_2)
        );

        List<BrandDto> result = brandService.getList();

        verify(brandRepository, Mockito.times(1)).findAll();

        assertThat(result).extracting(BrandDto::id)
                .containsExactly(BrandFixtures.BRAND_ID_1, BrandFixtures.BRAND_ID_2);
    }

    @Test
    void testGetBrandReturnsResult() throws DomainEntityNotFoundException {
        when(brandRepository.findById(BrandFixtures.BRAND_ID_1)).thenReturn(
                Optional.of(BrandFixtures.BRAND_ENTITY_1));

        BrandDto result = brandService.getBrand(BrandFixtures.BRAND_ID_1);

        verify(brandRepository, Mockito.times(1)).findById(BrandFixtures.BRAND_ID_1);

        assertThat(result).extracting(BrandDto::id).isEqualTo(BrandFixtures.BRAND_ID_1);
    }

    @Test
    void testGetBrandDoesNotFind() {
        when(brandRepository.findById(BrandFixtures.BRAND_ID_1)).thenReturn(
                Optional.empty());

        assertThatThrownBy(() -> brandService.getBrand(BrandFixtures.BRAND_ID_1))
            .isInstanceOf(DomainEntityNotFoundException.class);

        verify(brandRepository, Mockito.times(1)).findById(BrandFixtures.BRAND_ID_1);
    }
}
