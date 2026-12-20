package com.pluralsight.dealership.repositories;

import com.pluralsight.dealership.models.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {

    @Query("SELECT v FROM Vehicle v WHERE " +
            "(:minPrice IS NULL OR v.price >= :minPrice) AND " +
            "(:maxPrice IS NULL OR v.price <= :maxPrice) AND " +
            "(:make IS NULL OR LOWER(v.make) LIKE LOWER(CONCAT('%', :make, '%'))) AND " +
            "(:model IS NULL OR LOWER(v.model) LIKE LOWER(CONCAT('%', :model, '%'))) AND " +
            "(:minYear IS NULL OR v.year >= :minYear) AND " +
            "(:maxYear IS NULL OR v.year <= :maxYear) AND " +
            "(:color IS NULL OR LOWER(v.color) LIKE LOWER(CONCAT('%', :color, '%'))) AND " +
            "(:minMiles IS NULL OR v.mileage >= :minMiles) AND " +
            "(:maxMiles IS NULL OR v.mileage <= :maxMiles) AND " +
            "(:type IS NULL OR LOWER(v.bodyType) LIKE LOWER(CONCAT('%', :type, '%')))")
    List<Vehicle> searchVehicles(
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice,
            @Param("make") String make,
            @Param("model") String model,
            @Param("minYear") Integer minYear,
            @Param("maxYear") Integer maxYear,
            @Param("color") String color,
            @Param("minMiles") Integer minMiles,
            @Param("maxMiles") Integer maxMiles,
            @Param("type") String type
    );
}