package com.example.dealership_api.repositories;

import com.example.dealership_api.entities.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, String> {
    List<Vehicle> findByMakeContainingIgnoreCase(String make);
    List<Vehicle> findByModelContainingIgnoreCase(String model);

}
