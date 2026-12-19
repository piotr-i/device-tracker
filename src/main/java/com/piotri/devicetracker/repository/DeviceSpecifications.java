package com.piotri.devicetracker.repository;

import com.piotri.devicetracker.entity.Device;
import com.piotri.devicetracker.entity.DeviceState;
import org.springframework.data.jpa.domain.PredicateSpecification;

import java.util.UUID;

public class DeviceSpecifications {

    public static PredicateSpecification<Device> isNotDeleted() {
        return (from, builder) -> builder.notEqual(from.get("state"), DeviceState.DELETED);
    }

    public static PredicateSpecification<Device> hasState(DeviceState state) {
        if (state == null) {
            return PredicateSpecification.unrestricted();
        }
        return (from, builder) -> builder.equal(from.get("state"), state);
    }

    public static PredicateSpecification<Device> hasBrand(UUID brandId) {
        if (brandId == null) {
            return PredicateSpecification.unrestricted();
        }
        return (from, builder) -> builder.equal(from.get("brand").get("id"), brandId);
    }
}
