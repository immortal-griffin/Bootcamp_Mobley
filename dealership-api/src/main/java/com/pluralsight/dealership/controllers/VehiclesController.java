package com.pluralsight.dealership.controllers;

import com.pluralsight.dealership.models.Vehicle;
import com.pluralsight.dealership.services.VehiclesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehiclesController {

    @Autowired
    private VehiclesService vehiclesService;

    @GetMapping
    public List<Vehicle> getVehicles(
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) String make,
            @RequestParam(required = false) String model,
            @RequestParam(required = false) Integer minYear,
            @RequestParam(required = false) Integer maxYear,
            @RequestParam(required = false) String color,
            @RequestParam(required = false) Integer minMiles,
            @RequestParam(required = false) Integer maxMiles,
            @RequestParam(required = false) String type
    ) {
        return vehiclesService.getVehicles(
                minPrice, maxPrice, make, model, minYear, maxYear, color, minMiles, maxMiles, type
        );
    }

    @GetMapping("/{vin}")
    public Vehicle getVehicleByVin(@PathVariable int vin) {
        return vehiclesService.getVehicleByVin(vin);
    }

    @PostMapping
    public Vehicle addVehicle(@RequestBody Vehicle vehicle) {
        return vehiclesService.addVehicle(vehicle);
    }

    @PutMapping("/{vin}")
    public Vehicle updateVehicle(@PathVariable int vin, @RequestBody Vehicle vehicle) {
        return vehiclesService.updateVehicle(vin, vehicle);
    }

    @DeleteMapping("/{vin}")
    public void deleteVehicle(@PathVariable int vin) {
        vehiclesService.deleteVehicle(vin);
    }
}