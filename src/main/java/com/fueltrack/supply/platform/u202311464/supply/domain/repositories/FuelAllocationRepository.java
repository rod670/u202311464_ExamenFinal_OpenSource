package com.fueltrack.supply.platform.u202311464.supply.domain.repositories;

import com.fueltrack.supply.platform.u202311464.supply.domain.model.aggregates.FuelAlllocation;

public interface FuelAllocationRepository {
    FuelAlllocation save(FuelAlllocation fuelAllocation);
}