package com.fueltrack.supply.platform.u202311464.supply.infrastructure.persistence.jpa.entitites;

import com.fueltrack.supply.platform.u202311464.shared.infrastructure.persistence.jpa.entitites.AuditableAbstractPersistenceEntity;
import com.fueltrack.supply.platform.u202311464.supply.domain.model.valueobjects.AllocationStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "fuel_allocations")
@Getter
@Setter
@NoArgsConstructor
public class FuelAllocationEntity extends AuditableAbstractPersistenceEntity {

    @Column(name = "tank_id", nullable = false)
    private Long tankId;

    @Column(name = "customer_code", nullable = false, length = 6)
    private String customerCode;

    @Column(name = "requested_volume_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal requestedVolumeAmount;

    @Column(name = "requested_volume_unit", nullable = false, length = 5)
    private String requestedVolumeUnit;

    @Enumerated(EnumType.STRING)
    @Column(name = "allocation_status", nullable = false, length = 20)
    private AllocationStatus allocationStatus;

    @Column(name = "requested_at", nullable = false)
    private LocalDateTime requestedAt;
}
