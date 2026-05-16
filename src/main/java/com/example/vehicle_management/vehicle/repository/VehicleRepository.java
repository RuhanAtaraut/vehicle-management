package com.example.vehicle_management.vehicle.repository;

import com.example.vehicle_management.vehicle.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    // JpaRepository already gives you these for free:
    // save(vehicle)
    // findById(id)
    // findAll()
    // deleteById(id)
    // existsById(id)

    // Custom query - find vehicles by status
    List<Vehicle> findByStatus(String status);

}