package com.fueltrack.supply.platform.u202311464.supply.infrastructure.persistence.jpa.entitites;

import com.fueltrack.supply.platform.u202311464.supply.infrastructure.persistence.jpa.entities.FuelTankEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaFuelTankRepository extends JpaRepository<FuelTankEntity, Long> {
}