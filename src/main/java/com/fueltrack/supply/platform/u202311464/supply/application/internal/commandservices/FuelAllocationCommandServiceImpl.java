package com.fueltrack.supply.platform.u202311464.supply.application.internal.commandservices;

import com.fueltrack.supply.platform.u202311464.shared.application.result.ApplicationError;
import com.fueltrack.supply.platform.u202311464.shared.application.result.Result;
import com.fueltrack.supply.platform.u202311464.shared.infrastructure.events.DomainEventPublisher;
import com.fueltrack.supply.platform.u202311464.supply.domain.model.aggregates.FuelAllocation;
import com.fueltrack.supply.platform.u202311464.supply.domain.model.aggregates.FuelTank;
import com.fueltrack.supply.platform.u202311464.supply.domain.model.commands.CreateFuelAllocationCommand;
import com.fueltrack.supply.platform.u202311464.supply.domain.repositories.FuelAllocationRepository;
import com.fueltrack.supply.platform.u202311464.supply.domain.repositories.FuelTankRepository;
import com.fueltrack.supply.platform.u202311464.supply.domain.services.FuelAllocationCommandService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FuelAllocationCommandServiceImpl implements FuelAllocationCommandService {

    private final FuelAllocationRepository fuelAllocationRepository;
    private final FuelTankRepository fuelTankRepository;
    private final DomainEventPublisher domainEventPublisher;

    @Override
    @Transactional
    public Result<FuelAllocation> handle(CreateFuelAllocationCommand command) {
        FuelAllocation allocation = new FuelAllocation(command);

        Optional<FuelTank> tankOpt = fuelTankRepository.findById(command.tankId());
        if (tankOpt.isEmpty()) {
            return Result.failure(ApplicationError.notFound("error.tank.not.found"));
        }

        FuelTank tank = tankOpt.get();
        if (!tank.isEligibleForAllocation()) {
            return Result.failure(ApplicationError.conflict("error.tank.unavailable"));
        }

        if (!tank.getAvailableVolume().unit().equals(command.requestedVolume().unit())) {
            return Result.failure(ApplicationError.unprocessableEntity("error.volume.unit.mismatch"));
        }

        if (command.requestedVolume().amount().compareTo(tank.getAvailableVolume().amount()) > 0) {
            return Result.failure(ApplicationError.unprocessableEntity("error.volume.insufficient"));
        }

        FuelAllocation savedAllocation = fuelAllocationRepository.save(allocation);
        savedAllocation.markCreated();

        try {
            domainEventPublisher.publish(savedAllocation);
        } catch (IllegalStateException ex) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return Result.failure(ApplicationError.conflict(ex.getMessage()));
        } catch (ArithmeticException ex) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return Result.failure(ApplicationError.unprocessableEntity(ex.getMessage()));
        }

        return Result.success(savedAllocation);
    }
}