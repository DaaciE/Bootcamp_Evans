package com.example.dealership_api.services;

import com.example.dealership_api.entities.Vehicle;
import com.example.dealership_api.repositories.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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

    public Boolean delete(String vin){
        if(!vehicleRepository.existsById(vin)) {
            return false;
        }
        else {
            vehicleRepository.deleteById(vin);
            return true;
        }

    }




}
