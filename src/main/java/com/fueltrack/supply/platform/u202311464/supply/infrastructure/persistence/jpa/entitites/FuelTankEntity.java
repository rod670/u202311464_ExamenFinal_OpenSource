package com.fueltrack.supply.platform.u202311464.supply.infrastructure.persistence.jpa.entitites;

import com.fueltrack.supply.platform.u202311464.shared.infrastructure.persistence.jpa.entitites.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "fuel_tanks")
@Getter
@Setter
@NoArgsConstructor
public class FuelTankEntity extends AuditableAbstractPersistenceEntity {

    @Column(nullable = false, unique = true, length = 9)
    private String tankCode;

    @Column(nullable = false, length = 20)
    private String locationCode;

    @Column(name = "available_volume_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal availableVolumeAmount;

    @Column(name = "available_volume_unit", nullable = false, length = 5)
    private String availableVolumeUnit;

    @Column(name = "active_allocation_id")
    private Long activeAllocationId;

    @Version
    private Long version;
