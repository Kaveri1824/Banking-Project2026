package com.bank.User_Service;


import java.util.List;

public interface UserService {

    // Save new user
    UserEntity saveUser(UserEntity user);

    // Get all users
    List<UserEntity> getAllUsers();

    // Get user by ID
    UserEntity getUserById(Long id);

    // Update user
    UserEntity updateUser(Long id, UserEntity user);

    // Delete user
    void deleteUser(Long id);
}
