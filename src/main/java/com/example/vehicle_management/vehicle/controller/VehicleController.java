package com.example.vehicle_management.vehicle.controller;

import com.example.vehicle_management.vehicle.model.Vehicle;
import com.example.vehicle_management.vehicle.service.VehicleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    // POST /api/vehicles
    @PostMapping
    public ResponseEntity<Vehicle> addVehicle(@RequestBody Vehicle vehicle) {
        Vehicle saved = vehicleService.addVehicle(vehicle);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // GET /api/vehicles
    @GetMapping
    public ResponseEntity<List<Vehicle>> getAllVehicles() {
        return ResponseEntity.ok(vehicleService.getAllVehicles());
    }

    // GET /api/vehicles/1
    @GetMapping("/{id}")
    public ResponseEntity<Vehicle> getVehicleById(@PathVariable Long id) {
        return ResponseEntity.ok(vehicleService.getVehicleById(id));
    }

    // GET /api/vehicles/status?status=AVAILABLE
    @GetMapping("/status")
    public ResponseEntity<List<Vehicle>> getByStatus(@RequestParam String status) {
        return ResponseEntity.ok(vehicleService.getVehiclesByStatus(status));
    }

    // PUT /api/vehicles/1/status?status=LEASED
    @PutMapping("/{id}/status")
    public ResponseEntity<Vehicle> updateStatus(@PathVariable Long id,
                                                @RequestParam String status) {
        return ResponseEntity.ok(vehicleService.updateStatus(id, status));
    }

    // DELETE /api/vehicles/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable Long id) {
        vehicleService.deleteVehicle(id);
        return ResponseEntity.noContent().build();
    }
    // PUT /api/vehicles/1/assign?userId=1
    @PutMapping("/{vehicleId}/assign")
    public ResponseEntity<Vehicle> assignVehicle(
            @PathVariable Long vehicleId,
            @RequestParam Long userId) {
        return ResponseEntity.ok(vehicleService.assignVehicleToUser(vehicleId, userId));
    }
}