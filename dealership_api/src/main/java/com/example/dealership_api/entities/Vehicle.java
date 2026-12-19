package com.example.dealership_api.entities;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity

@NoArgsConstructor
@Getter
@Setter
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    @NotBlank(message = "VIN is required")
    private String vin;

    @NotBlank(message = "")
    private Integer year;

    @NotBlank(message = "")
    private String make;

    @NotBlank(message = "")
    private String model;

    @NotBlank(message = "")
    @Enumerated(EnumType.STRING)
    private VehicleType vehicleType;

    @NotBlank(message = "")
    private String color;

    @NotBlank(message = "")
    private Integer mileage;

    @NotBlank(message = "")
    private BigDecimal price;

    @NotBlank(message = "")
    private Boolean sold;
}
