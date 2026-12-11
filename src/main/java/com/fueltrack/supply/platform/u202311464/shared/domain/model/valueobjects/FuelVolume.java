package com.fueltrack.supply.platform.u202311464.shared.domain.model.valueobjects;

import java.math.BigDecimal;

public record FuelVolume(BigDecimal amount, String unit) {

    private static final Set<String> VALID_UNITS = Set.of("L", "M3");
    private static final BigDecimal MAX_AMOUNT = new BigDecimal("9999999999999.99");

    public FuelVolume {
        if (amount == null) {
            throw new IllegalArgumentException("error.volume.amount.required");
        }
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("error.volume.amount.negative");
        }
        if (amount.compareTo(MAX_AMOUNT) > 0) {
            throw new IllegalArgumentException("error.volume.amount.overflow");
        }
        if (amount.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("error.volume.amount.scale");
        }
        if (unit == null || !VALID_UNITS.contains(unit)) {
            throw new IllegalArgumentException("error.volume.unit.invalid");
        }
    }

    public FuelVolume subtract(FuelVolume other) {
        if (other == null) {
            throw new IllegalArgumentException("error.volume.amount.required");
        }
        if (!this.unit.equals(other.unit)) {
            throw new IllegalArgumentException("error.volume.unit.mismatch");
        }
        BigDecimal result = this.amount.subtract(other.amount);
        if (result.compareTo(BigDecimal.ZERO) < 0) {
            throw new ArithmeticException("error.volume.insufficient");
        }
        return new FuelVolume(result, this.unit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FuelVolume that)) return false;
        return amount.compareTo(that.amount) == 0 && Objects.equals(unit, that.unit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros(), unit);
    }
}