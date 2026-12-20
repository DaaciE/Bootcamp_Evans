package com.example.dealership_api.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "Vehicles")
@NoArgsConstructor
@Getter
@Setter
public class Vehicle {

    @Id
    @NotBlank(message = "VIN is required")
    @Size(min = 17, max = 17, message = "VIN must be 17 characters")
    @Column(name = "VIN", nullable = false, length = 17)
    private String vin;

    @NotNull(message = "Year is required")
    @Min(value = 1886, message = "Invalid manufacturing year")
    @Max(value = 2027, message = "Invalid manufacturing year")
    @Column(name = "year", nullable = false)
    private Integer year;

    @NotBlank(message = "Make is required")
    @Size(max = 100, message = "Make cannot exceed 100 characters")
    @Column(name = "make", nullable = false, length = 100)
    private String make;

    @NotBlank(message = "Model is required")
    @Size(max = 100, message = "Model cannot exceed 100 characters")
    @Column(name = "model", nullable = false, length = 100)
    private String model;

    @NotBlank(message = "Color is required")
    @Size(max = 100, message = "Color cannot exceed 100 characters")
    @Column(name = "color", nullable = false, length = 100)
    private String color;

    @NotNull(message = "Vehicle type is required")
    @Enumerated(EnumType.ORDINAL)
    @Column(name = "vehicleType", nullable = false)
    private VehicleType vehicleType;

    @NotNull(message = "Odometer reading is required")
    @PositiveOrZero(message = "Odometer cannot be negative")
    @Column(name = "odometer", nullable = false)
    private Integer odometer;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be greater than zero")
    @Digits(integer = 8, fraction = 2, message = "Invalid price format")
    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @NotNull(message = "Sold status is required")
    @Column(name = "sold", nullable = false)
    private Boolean sold;

}
