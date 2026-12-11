package com.fueltrack.supply.platform.u202311464.supply.application.internal.eventhandlers;


import com.fueltrack.supply.platform.u202311464.shared.domain.model.valueobjects.FuelVolume;
import com.fueltrack.supply.platform.u202311464.supply.domain.model.aggregates.FuelTank;
import com.fueltrack.supply.platform.u202311464.supply.domain.repositories.FuelTankRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ApplicationReadyEventHandler {

    private final FuelTankRepository fuelTankRepository;

    @EventListener
    @Transactional
    public void on(ApplicationReadyEvent event) {
        if (fuelTankRepository.existsAny()) {
            return;
        }
        List<FuelTank> initialTanks = List.of(
                new FuelTank("FT-530001", "LIM01", new FuelVolume(new BigDecimal("15000.00"), "L")),
                new FuelTank("FT-530002", "LIM02", new FuelVolume(new BigDecimal("42.50"), "M3")),
                new FuelTank("FT-530003", "LIM03", new FuelVolume(new BigDecimal("0.00"), "L")),
                new FuelTank("FT-530004", "LIM04", new FuelVolume(new BigDecimal("7850.75"), "L"))
        );
        fuelTankRepository.saveAll(initialTanks);
    }
}