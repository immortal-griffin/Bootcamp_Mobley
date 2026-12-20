package com.pluralsight.dealership.services;

import com.pluralsight.dealership.models.Vehicle;
import com.pluralsight.dealership.repositories.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class VehiclesService {

    @Autowired
    private VehicleRepository vehicleRepository;

    public List<Vehicle> getVehicles(BigDecimal minPrice, BigDecimal maxPrice, String make,
                                     String model, Integer minYear, Integer maxYear,
                                     String color, Integer minMiles, Integer maxMiles,
                                     String type) {
        return vehicleRepository.searchVehicles(
                minPrice, maxPrice, make, model, minYear, maxYear, color, minMiles, maxMiles, type
        );
    }

    public Vehicle getVehicleByVin(int vin) {
        return vehicleRepository.findById(vin).orElse(null);
    }

    public Vehicle addVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public Vehicle updateVehicle(int vin, Vehicle updatedVehicle) {
        Vehicle existingVehicle = vehicleRepository.findById(vin).orElse(null);

        if (existingVehicle != null) {
            existingVehicle.setYear(updatedVehicle.getYear());
            existingVehicle.setMake(updatedVehicle.getMake());
            existingVehicle.setModel(updatedVehicle.getModel());
            existingVehicle.setBodyType(updatedVehicle.getBodyType());
            existingVehicle.setColor(updatedVehicle.getColor());
            existingVehicle.setMileage(updatedVehicle.getMileage());
            existingVehicle.setPrice(updatedVehicle.getPrice());
            existingVehicle.setSold(updatedVehicle.isSold());

            return vehicleRepository.save(existingVehicle);
        }

        return null;
    }

    public void deleteVehicle(int vin) {
        vehicleRepository.deleteById(vin);
    }
}