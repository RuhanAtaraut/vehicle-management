package com.example.vehicle_management.vehicle.model;


import com.example.vehicle_management.user.model.User;
import jakarta.persistence.*;
import lombok.Data;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

@Data
@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String brand;
    private String model;
    private String licensePlate;
    private String status; // AVAILABLE, LEASED, IN_REPAIR

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User assignedUser;

}

