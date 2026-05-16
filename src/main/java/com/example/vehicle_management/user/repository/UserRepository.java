package com.example.vehicle_management.user.repository;

import com.example.vehicle_management.user.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by email - useful for login/search
    Optional<User> findByEmail(String email);

    // Find user by license number - relevant for Arval
    Optional<User> findByLicenseNumber(String licenseNumber);
}