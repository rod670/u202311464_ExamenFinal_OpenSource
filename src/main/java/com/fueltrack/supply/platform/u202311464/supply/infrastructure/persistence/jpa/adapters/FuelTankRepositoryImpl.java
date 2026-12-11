package com.fueltrack.supply.platform.u202311464.supply.infrastructure.persistence.jpa.adapters;

import com.fueltrack.supply.platform.u202311464.shared.domain.model.valueobjects.FuelVolume;
import com.fueltrack.supply.platform.u202311464.supply.domain.model.aggregates.FuelTank;
import com.fueltrack.supply.platform.u202311464.supply.domain.repositories.FuelTankRepository;
import com.fueltrack.supply.platform.u202311464.supply.infrastructure.persistence.jpa.entities.FuelTankEntity;
import com.fueltrack.supply.platform.u202311464.supply.infrastructure.persistence.jpa.repositories.JpaFuelTankRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class FuelTankRepositoryImpl implements FuelTankRepository {

    private final JpaFuelTankRepository jpaFuelTankRepository;

    @Override
    public Optional<FuelTank> findById(Long id) {
        return jpaFuelTankRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<FuelTank> findAll() {
        return jpaFuelTankRepository.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public boolean existsAny() {
        return jpaFuelTankRepository.count() > 0;
    }

    @Override
    public FuelTank save(FuelTank fuelTank) {
        FuelTankEntity entity;
        if (fuelTank.getId() != null) {
            entity = jpaFuelTankRepository.findById(fuelTank.getId())
                    .orElseGet(FuelTankEntity::new);
            Long originalVersion = entity.getVersion();
            entity.setTankCode(fuelTank.getTankCode());
            entity.setLocationCode(fuelTank.getLocationCode());
            entity.setAvailableVolumeAmount(fuelTank.getAvailableVolume().amount());
            entity.setAvailableVolumeUnit(fuelTank.getAvailableVolume().unit());
            entity.setActiveAllocationId(fuelTank.getActiveAllocationId());
            entity.setVersion(originalVersion);
        } else {
            entity = toNewEntity(fuelTank);
        }
        FuelTankEntity saved = jpaFuelTankRepository.saveAndFlush(entity);
        return toDomain(saved);
    }

    @Override
    public List<FuelTank> saveAll(List<FuelTank> fuelTanks) {
        List<FuelTankEntity> entities = fuelTanks.stream().map(this::toNewEntity).toList();
        return jpaFuelTankRepository.saveAll(entities).stream().map(this::toDomain).toList();
    }

    private FuelTank toDomain(FuelTankEntity entity) {
        return new FuelTank(
                entity.getId(),
                entity.getTankCode(),
                entity.getLocationCode(),
                new FuelVolume(entity.getAvailableVolumeAmount(), entity.getAvailableVolumeUnit()),
                entity.getActiveAllocationId()
        );
    }

    private FuelTankEntity toNewEntity(FuelTank domain) {
        FuelTankEntity entity = new FuelTankEntity();
        entity.setTankCode(domain.getTankCode());
        entity.setLocationCode(domain.getLocationCode());
        entity.setAvailableVolumeAmount(domain.getAvailableVolume().amount());
        entity.setAvailableVolumeUnit(domain.getAvailableVolume().unit());
        entity.setActiveAllocationId(domain.getActiveAllocationId());
        return entity;
    }
}