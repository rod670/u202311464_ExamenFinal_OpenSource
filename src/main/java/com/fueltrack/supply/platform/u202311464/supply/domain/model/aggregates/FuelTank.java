package com.fueltrack.supply.platform.u202311464.supply.domain.model.aggregates;

import com.fueltrack.supply.platform.u202311464.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.fueltrack.supply.platform.u202311464.shared.domain.model.valueobjects.FuelVolume;
import com.fueltrack.supply.platform.u202311464.supply.domain.model.valueobjects.TankStatus;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.regex.Pattern;

@Getter
public class FuelTank extends AbstractDomainAggregateRoot<FuelTank> {

    private static final Pattern TANK_CODE_PATTERN = Pattern.compile("^FT-\\d{6}$");

    private Long id;
    private String tankCode;
    private String locationCode;
    private FuelVolume availableVolume;
    private Long activeAllocationId;

    public FuelTank(String tankCode, String locationCode, FuelVolume availableVolume) {
        if (tankCode == null || !TANK_CODE_PATTERN.matcher(tankCode).matches()) {
            throw new IllegalArgumentException("error.tank.code.invalid");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("error.tank.location.required");
        }
        if (availableVolume == null) {
            throw new IllegalArgumentException("error.volume.amount.required");
        }
        this.tankCode = tankCode;
        this.locationCode = locationCode;
        this.availableVolume = availableVolume;
        this.activeAllocationId = null;
    }

    public FuelTank(Long id, String tankCode, String locationCode, FuelVolume availableVolume, Long activeAllocationId) {
        this.id = id;
        this.tankCode = tankCode;
        this.locationCode = locationCode;
        this.availableVolume = availableVolume;
        this.activeAllocationId = activeAllocationId;
    }

    public TankStatus getTankStatus() {
        if (availableVolume != null
                && availableVolume.amount().compareTo(BigDecimal.ZERO) > 0
                && activeAllocationId == null) {
            return TankStatus.AVAILABLE;
        }
        return TankStatus.UNAVAILABLE;
    }

    public boolean isEligibleForAllocation() {
        return getTankStatus() == TankStatus.AVAILABLE;
    }

    public void allocate(Long allocationId, FuelVolume requestedVolume) {
        if (!isEligibleForAllocation()) {
            throw new IllegalStateException("error.tank.unavailable");
        }
        this.availableVolume = this.availableVolume.subtract(requestedVolume);
        this.activeAllocationId = allocationId;
    }
}