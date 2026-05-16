package com.example.vehicle_management.vehicle.service;

import com.example.vehicle_management.vehicle.model.Vehicle;
import java.util.List;

public interface VehicleService {

    Vehicle addVehicle(Vehicle vehicle);
    Vehicle getVehicleById(Long id);
    List<Vehicle> getAllVehicles();
    List<Vehicle> getVehiclesByStatus(String status);
    Vehicle updateStatus(Long id, String status);
    void deleteVehicle(Long id);
    Vehicle assignVehicleToUser(Long vehicleId, Long userId);
}