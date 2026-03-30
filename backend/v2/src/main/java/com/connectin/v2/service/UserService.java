package com.connectin.v2.service;

import com.connectin.v2.DTO.UserUpdateDTO;
import com.connectin.v2.entity.User;
import com.connectin.v2.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service

public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public User updateUser(Long id, UserUpdateDTO updateDTO) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setFirstName(updateDTO.getFirst_name());
        user.setLastName(updateDTO.getLast_name());
        user.setEmail(updateDTO.getEmail());
        user.setAvatar(updateDTO.getAvatarUrl());

        return userRepository.save(user);
    }
}