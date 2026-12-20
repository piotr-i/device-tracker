package com.piotri.devicetracker.entity;

import com.piotri.devicetracker.exception.DomainRuleViolationException;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "devices")
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@EntityListeners(AuditingEntityListener.class)
public class Device implements DeviceView {

    @Id
    @GeneratedValue
    @UuidGenerator(style = UuidGenerator.Style.VERSION_7)
    @EqualsAndHashCode.Include
    @Column(nullable = false, updatable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id", nullable = false)
    private Brand brand;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DeviceState state;

    @CreatedDate
    private Instant createdAt;

    @CreatedBy
    private String createdBy;

    @LastModifiedDate
    private Instant updatedAt;

    @LastModifiedBy
    private String updatedBy;

    public boolean canNameOrBrandBeUpdated() {
        return !state.equals(DeviceState.DELETED) && !state.equals(DeviceState.IN_USE);
    }

    public boolean canStateBeUpdated() {
        return !state.equals(DeviceState.DELETED);
    }

    public boolean canBeDeleted() {
        return !state.equals(DeviceState.DELETED) && !state.equals(DeviceState.IN_USE);
    }

    public void updateState(DeviceState newState) throws DomainRuleViolationException {
        if (newState.equals(DeviceState.DELETED) || !canStateBeUpdated()) {
            throw new DomainRuleViolationException("Device state cannot be updated");
        }
        this.state = newState;
    }

    public void markDeleted() throws DomainRuleViolationException {
        if (!canBeDeleted()) {
            throw new DomainRuleViolationException("Device state cannot be deleted");
        }
        this.state = DeviceState.DELETED;
    }

    public void updateBrand(Brand newBrand) throws DomainRuleViolationException {
        if (!canNameOrBrandBeUpdated()) {
            throw new DomainRuleViolationException("Device brand cannot be updated");
        }
        this.brand = newBrand;
    }

    public void updateName(String newName) throws DomainRuleViolationException {
        if (!canNameOrBrandBeUpdated()) {
            throw new DomainRuleViolationException("Device name cannot be updated");
        }
        this.name = newName;
    }
}
