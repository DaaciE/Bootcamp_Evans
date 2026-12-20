package com.example.dealership_api.services;

import com.example.dealership_api.dto.VehiclePatchRequest;
import com.example.dealership_api.entities.Vehicle;
import com.example.dealership_api.entities.VehicleType;
import com.example.dealership_api.mappers.VehicleMapper;
import com.example.dealership_api.repositories.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {
    @Autowired
    VehicleRepository vehicleRepository;

    public List<Vehicle> getAllVehicles(){
        return vehicleRepository.findAll();
    }

    public Vehicle getVehicleByVin(String vin){
        return vehicleRepository.findById(vin).orElse(null);
    }

    public Vehicle create(Vehicle vehicle){
        if (vehicleRepository.existsById(vehicle.getVin())){
            return null;
        }

        return vehicleRepository.save(vehicle);
    }

    public Vehicle update(String vin, Vehicle vehicle){
        if(!vehicleRepository.existsById(vin)){
            return null;
        }
        if(!vin.equals(vehicle.getVin())){
            throw new IllegalArgumentException("VIN cannot be changed.");
        }

        return vehicleRepository.save(vehicle);
        }

    public Vehicle patch(String vin, VehiclePatchRequest patch) {
        Vehicle vehicle = vehicleRepository.findById(vin).orElse(null);

        if (vehicle == null) {
            return null;
        }

        if (patch.vin() != null && !vin.equals(patch.vin())) {
            throw new IllegalArgumentException("VIN cannot be changed.");
        }

        VehicleMapper.applyPatch(vehicle, patch);

        return vehicleRepository.save(vehicle);
    }

    public boolean delete(String vin){
        if(!vehicleRepository.existsById(vin)) {
            return false;
        }
        else {
            vehicleRepository.deleteById(vin);
            return true;
        }

    }

    public List<Vehicle> searchVehicles(
            String make,
            String model,
            String color,
            VehicleType type,
            Integer minYear,
            Integer maxYear,
            Integer minMiles,
            Integer maxMiles,
            BigDecimal minPrice,
            BigDecimal maxPrice
            ){

        return vehicleRepository.findAll()
                .stream()
                .filter(vehicle -> make == null || vehicle.getMake().equalsIgnoreCase(make))
                .filter(vehicle -> model == null || vehicle.getModel().equalsIgnoreCase(model))
                .filter(vehicle -> color == null || vehicle.getColor().equalsIgnoreCase(color))
                .filter(vehicle -> type == null || vehicle.getVehicleType() == type)
                .filter(vehicle -> minYear == null || vehicle.getYear() >= minYear)
                .filter(vehicle -> maxYear == null || vehicle.getYear() <= maxYear)
                .filter(vehicle -> minMiles == null || vehicle.getOdometer() >= minMiles)
                .filter(vehicle -> maxMiles == null || vehicle.getOdometer() <= maxMiles)
                .filter(vehicle -> minPrice == null || vehicle.getPrice().compareTo(minPrice) >= 0)
                .filter(vehicle -> maxPrice == null || vehicle.getPrice().compareTo(maxPrice) <= 0)
                .toList();

    }

}
