package com.example.dealership_api.dto;

import com.example.dealership_api.entities.VehicleType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record VehiclePatchRequest(
        @Size(min = 17, max = 17) @Pattern(regexp = "(?s).*\\S.*") String vin,
        @Min(1886) @Max(2027) Integer year,
        @Size(min = 1, max = 100) @Pattern(regexp = "(?s).*\\S.*") String make,
        @Size(min = 1, max = 100) @Pattern(regexp = "(?s).*\\S.*") String model,
        @Size(min = 1, max = 100) @Pattern(regexp = "(?s).*\\S.*") String color,
        VehicleType vehicleType,
        @PositiveOrZero Integer odometer,
        @Positive @Digits(integer = 8, fraction = 2) BigDecimal price,
        Boolean sold
) {
}
