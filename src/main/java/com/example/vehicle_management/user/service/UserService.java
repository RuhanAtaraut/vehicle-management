package com.example.vehicle_management.user.service;

import com.example.vehicle_management.user.model.User;
import java.util.List;

public interface UserService {

    User createUser(User user);
    User getUserById(Long id);
    User getUserByEmail(String email);
    List<User> getAllUsers();
    User updateUser(Long id, User updatedUser);
    void deleteUser(Long id);
}