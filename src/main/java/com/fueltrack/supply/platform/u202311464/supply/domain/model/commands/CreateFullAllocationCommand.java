package com.fueltrack.supply.platform.u202311464.supply.domain.model.commands;

import com.fueltrack.supply.platform.u202311464.shared.domain.model.valueobjects.FuelVolume;

import java.time.LocalDateTime;

public record CreateFuelAllocationCommand(
        Long tankId,
        String customerCode,
        FuelVolume requestedVolume,
        LocalDateTime requestedAt
) {
}