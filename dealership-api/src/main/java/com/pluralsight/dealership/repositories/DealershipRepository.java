package com.pluralsight.dealership.repositories;

import com.pluralsight.dealership.models.Dealership;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DealershipRepository extends JpaRepository<Dealership, Integer> {
}