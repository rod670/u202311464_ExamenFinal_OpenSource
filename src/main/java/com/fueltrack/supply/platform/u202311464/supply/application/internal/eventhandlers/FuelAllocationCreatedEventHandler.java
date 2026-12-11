package com.fueltrack.supply.platform.u202311464.supply.application.internal.eventhandlers;

import com.fueltrack.supply.platform.u202311464.supply.domain.model.aggregates.FuelTank;
import com.fueltrack.supply.platform.u202311464.supply.domain.model.events.FuelAllocationCreatedEvent;
import com.fueltrack.supply.platform.u202311464.supply.domain.repositories.FuelTankRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
@RequiredArgsConstructor
public class FuelAllocationCreatedEventHandler {

    private final FuelTankRepository fuelTankRepository;

    @EventListener
    public void on(FuelAllocationCreatedEvent event) {
        FuelTank tank = fuelTankRepository.findById(event.tankId())
                .orElseThrow(() -> new IllegalArgumentException("error.tank.not.found"));

        if (Objects.equals(tank.getActiveAllocationId(), event.allocationId())) {
            return;
        }

        if (!tank.getAvailableVolume().unit().equals(event.requestedVolume().unit())) {
            throw new IllegalStateException("error.volume.unit.mismatch");
        }

        tank.allocate(event.allocationId(), event.requestedVolume());
        fuelTankRepository.save(tank);
    }
}