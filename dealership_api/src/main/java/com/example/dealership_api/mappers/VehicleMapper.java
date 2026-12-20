package com.example.dealership_api.mappers;

import com.example.dealership_api.dto.VehiclePatchRequest;
import com.example.dealership_api.entities.Vehicle;

public class VehicleMapper {

    public static void applyPatch(
            Vehicle vehicle,
            VehiclePatchRequest patch) {

        if (patch.year() != null) {
            vehicle.setYear(patch.year());
        }

        if (patch.make() != null) {
            vehicle.setMake(patch.make());
        }

        if (patch.model() != null) {
            vehicle.setModel(patch.model());
        }

        if (patch.color() != null) {
            vehicle.setColor(patch.color());
        }

        if (patch.vehicleType() != null) {
            vehicle.setVehicleType(patch.vehicleType());
        }

        if (patch.odometer() != null) {
            vehicle.setOdometer(patch.odometer());
        }

        if (patch.price() != null) {
            vehicle.setPrice(patch.price());
        }

        if (patch.sold() != null) {
            vehicle.setSold(patch.sold());
        }

    }
}
