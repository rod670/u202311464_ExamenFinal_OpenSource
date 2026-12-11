package com.fueltrack.supply.platform.u202311464.supply.domain.model.events;

import com.fueltrack.supply.platform.u202311464.shared.domain.model.valueobjects.FuelVolume;

import java.time.LocalDateTime;

public record FuelAllocationCreatedEvent(
        Long tankId,
        Long allocationId,
        FuelVolume requestedVolume,
        LocalDateTime requestedAt
) {
}
