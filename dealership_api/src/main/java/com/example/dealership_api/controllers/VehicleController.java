package com.example.dealership_api.controllers;

import com.example.dealership_api.entities.Vehicle;
import com.example.dealership_api.services.VehicleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.HTML;
import java.util.List;


@RestController
@RequestMapping("/vehicles")
public class VehicleController {
    @Autowired
    private VehicleService vehicleService;

    @GetMapping
    public ResponseEntity<List<Vehicle>> getAllVehicles(){
        List<Vehicle> vehicles = vehicleService.getAllVehicles();

        return new ResponseEntity<>(vehicles, HttpStatus.OK);
    }

    @GetMapping("/{vin}")
    public ResponseEntity<Vehicle> getVehicleByVin(@PathVariable String vin){

        Vehicle vehicle = vehicleService.getVehicleByVin(vin);

        if(vehicle == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(vehicle, HttpStatus.OK);
        }

    }

    @PostMapping
    public ResponseEntity<Vehicle> createVehicle (@RequestBody @Valid Vehicle vehicle){
        Vehicle newVehicle = vehicleService.create(vehicle);

        if(newVehicle == null){
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }else {
            return new ResponseEntity<>(newVehicle,HttpStatus.CREATED);
        }
    }

    @PutMapping("/{vin}")
    public ResponseEntity<Vehicle> updateVehicle(@RequestBody @Valid Vehicle updateVehicle, @PathVariable String vin){

        try {
            Vehicle updatedVehicle = vehicleService.update(vin, updateVehicle);

            if (updatedVehicle == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            } else {
                return new ResponseEntity<>(updatedVehicle, HttpStatus.OK);
            }
        }catch (IllegalArgumentException e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{vin}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable String vin){

        try {
            boolean deleteSuccessful = vehicleService.delete(vin);

            if (deleteSuccessful) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (DataIntegrityViolationException e) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }



}
