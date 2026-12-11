package com.fueltrack.supply.platform.u202311464.supply.infrastructure.persistence.jpa.adapters;

import com.fueltrack.supply.platform.u202311464.shared.domain.model.valueobjects.FuelVolume;
import com.fueltrack.supply.platform.u202311464.supply.domain.model.aggregates.FuelAllocation;
import com.fueltrack.supply.platform.u202311464.supply.domain.repositories.FuelAllocationRepository;
import com.fueltrack.supply.platform.u202311464.supply.infrastructure.persistence.jpa.entities.FuelAllocationEntity;
import com.fueltrack.supply.platform.u202311464.supply.infrastructure.persistence.jpa.repositories.JpaFuelAllocationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FuelAllocationRepositoryImpl implements FuelAllocationRepository {

    private final JpaFuelAllocationRepository jpaFuelAllocationRepository;

    @Override
    public FuelAllocation save(FuelAllocation fuelAllocation) {
        FuelAllocationEntity entity = new FuelAllocationEntity();
        entity.setTankId(fuelAllocation.getTankId());
        entity.setCustomerCode(fuelAllocation.getCustomerCode());
        entity.setRequestedVolumeAmount(fuelAllocation.getRequestedVolume().amount());
        entity.setRequestedVolumeUnit(fuelAllocation.getRequestedVolume().unit());
        entity.setAllocationStatus(fuelAllocation.getAllocationStatus());
        entity.setRequestedAt(fuelAllocation.getRequestedAt());
        FuelAllocationEntity saved = jpaFuelAllocationRepository.saveAndFlush(entity);
        return new FuelAllocation(
                saved.getId(),
                saved.getTankId(),
                saved.getCustomerCode(),
                new FuelVolume(saved.getRequestedVolumeAmount(), saved.getRequestedVolumeUnit()),
                saved.getAllocationStatus(),
                saved.getRequestedAt()
        );
    }
}
