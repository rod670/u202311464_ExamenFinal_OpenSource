package com.fueltrack.supply.platform.u202311464.supply.domain.services;

import com.fueltrack.supply.platform.u202311464.supply.domain.model.aggregates.FuelTank;
import com.fueltrack.supply.platform.u202311464.supply.domain.model.queries.GetAllFuelTanksQuery;

import java.util.List;

public interface FuelTankQueryService {
    List<FuelTank> handle(GetAllFuelTanksQuery query);
}