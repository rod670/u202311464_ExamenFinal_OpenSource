package com.fueltrack.supply.platform.u202311464.supply.domain.repositories;

import com.fueltrack.supply.platform.u202311464.supply.domain.model.aggregates.FuelTank;

public interface FuelTankRepository {
    Optional<FuelTank> findById(Long id);
    List<FuelTank> findAll();
    boolean existsAny();
    FuelTank save(FuelTank fuelTank);
    List<FuelTank> saveAll(List<FuelTank> fuelTanks);
}