package com.example.dealership_api.controllers;

import com.example.dealership_api.entities.Vehicle;
import com.example.dealership_api.services.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {
    @Autowired
    private VehicleService vehicleService;

    @GetMapping
    public ResponseEntity<List<Vehicle>> getAllVehicles(){
        List<Vehicle> vehicles = vehicleService.getAllVehicles();

        return new ResponseEntity<>(vehicles, HttpStatus.OK);
    }

    @GetMapping("/{VIN}")
    public ResponseEntity<Vehicle> getVehicleByVin(@PathVariable String vin){
        if (vehicleRepository.existsById(vehicle.getVin())){
            return new ResponseEntity<>(, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }



}
