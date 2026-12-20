package com.example.dealership_api.repositories;

import com.example.dealership_api.entities.Vehicle;
import com.example.dealership_api.entities.VehicleType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, String>{


}
