package com.bank.User_Service;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserEntity saveUser(UserEntity user) {
        return userRepository.save(user);
    }

    @Override
    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public UserEntity getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("User not found with ID: " + id));
    }

    @Override
    public UserEntity updateUser(Long id, UserEntity user) {

        UserEntity existingUser = userRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("User not found with ID: " + id));

        // Update fields
        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());

        return userRepository.save(existingUser);
    }

    @Override
    public void deleteUser(Long id) {

        UserEntity user = userRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("User not found with ID: " + id));

        userRepository.delete(user);
    }
}


