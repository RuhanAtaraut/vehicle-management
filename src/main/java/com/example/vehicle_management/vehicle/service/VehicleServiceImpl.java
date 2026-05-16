package com.example.vehicle_management.vehicle.service;

import com.example.vehicle_management.user.model.User;
import com.example.vehicle_management.user.repository.UserRepository;
import com.example.vehicle_management.vehicle.model.Vehicle;
import com.example.vehicle_management.vehicle.repository.VehicleRepository;
import org.springframework.stereotype.Service;
import com.example.vehicle_management.vehicle.exception.ResourceNotFoundException;
import java.util.List;

@Service
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;
    private final UserRepository userRepository;


    // Constructor injection - no @Autowired needed in modern Spring
    public VehicleServiceImpl(VehicleRepository vehicleRepository,
                              UserRepository userRepository) {
        this.vehicleRepository = vehicleRepository;
        this.userRepository = userRepository;
    }


    @Override
    public Vehicle addVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    @Override
    public Vehicle getVehicleById(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id: " + id));
    }

    @Override
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    @Override
    public List<Vehicle> getVehiclesByStatus(String status) {
        return vehicleRepository.findByStatus(status);
    }

    @Override
    public Vehicle updateStatus(Long id, String status) {
        Vehicle vehicle = getVehicleById(id);
        vehicle.setStatus(status);
        return vehicleRepository.save(vehicle);
    }

    @Override
    public void deleteVehicle(Long id) {
        vehicleRepository.deleteById(id);
    }

    @Override
    public Vehicle assignVehicleToUser(Long vehicleId, Long userId) {
        Vehicle vehicle = getVehicleById(vehicleId);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + userId));
        vehicle.setAssignedUser(user);
        vehicle.setStatus("LEASED");
        return vehicleRepository.save(vehicle);
    }


}
