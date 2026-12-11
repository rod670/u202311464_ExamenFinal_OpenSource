package com.fueltrack.supply.platform.u202311464.supply.domain.services;

import com.fueltrack.supply.platform.u202311464.shared.application.result.Result;
import com.fueltrack.supply.platform.u202311464.supply.domain.model.aggregates.FuelAlllocation;
import com.fueltrack.supply.platform.u202311464.supply.domain.model.commands.CreateFuelAllocationCommand;

public interface FuelAllocationCommandService {
    Result<FuelAlllocation> handle(CreateFuelAllocationCommand command);
}