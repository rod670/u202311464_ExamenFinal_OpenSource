package com.fueltrack.supply.platform.u202311464.supply.domain.model.aggregates;


import com.fueltrack.supply.platform.u202311464.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.fueltrack.supply.platform.u202311464.shared.domain.model.valueobjects.FuelVolume;
import com.fueltrack.supply.platform.u202311464.supply.domain.model.commands.CreateFuelAllocationCommand;
import com.fueltrack.supply.platform.u202311464.supply.domain.model.events.FuelAllocationCreatedEvent;
import com.fueltrack.supply.platform.u202311464.supply.domain.model.valueobjects.AllocationStatus;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.regex.Pattern;

@Getter
public class FuelAlllocation extends AbstractDomainAggregateRoot<FuelAlllocation> {

    private static final Pattern CUSTOMER_CODE_PATTERN = Pattern.compile("^[A-Z]{3}\\d{3}$");
    private static final ZoneId LIMA_ZONE = ZoneId.of("America/Lima");

    private Long id;
    private Long tankId;
    private String customerCode;
    private FuelVolume requestedVolume;
    private AllocationStatus allocationStatus;
    private LocalDateTime requestedAt;

    public FuelAllocation(CreateFuelAllocationCommand command) {
        if (command == null || command.tankId() == null || command.tankId() <= 0) {
            throw new IllegalArgumentException("error.allocation.tank.required");
        }
        if (command.customerCode() == null || !CUSTOMER_CODE_PATTERN.matcher(command.customerCode()).matches()) {
            throw new IllegalArgumentException("error.allocation.customer.invalid");
        }
        if (command.requestedVolume() == null || command.requestedVolume().amount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("error.allocation.volume.positive");
        }
        if (command.requestedAt() == null || command.requestedAt().isAfter(LocalDateTime.now(LIMA_ZONE))) {
            throw new IllegalArgumentException("error.allocation.date.invalid");
        }
        this.tankId = command.tankId();
        this.customerCode = command.customerCode();
        this.requestedVolume = command.requestedVolume();
        this.allocationStatus = AllocationStatus.PENDING;
        this.requestedAt = command.requestedAt();
    }

    public FuelAllocation(Long id, Long tankId, String customerCode, FuelVolume requestedVolume,
                          AllocationStatus allocationStatus, LocalDateTime requestedAt) {
        this.id = id;
        this.tankId = tankId;
        this.customerCode = customerCode;
        this.requestedVolume = requestedVolume;
        this.allocationStatus = allocationStatus;
        this.requestedAt = requestedAt;
    }

    public void markCreated() {
        this.registerDomainEvent(new FuelAllocationCreatedEvent(
                this.tankId,
                this.id,
                this.requestedVolume,
                this.requestedAt
        ));
    }
}