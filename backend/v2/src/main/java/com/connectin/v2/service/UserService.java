package com.connectin.v2.service;

import com.connectin.v2.DTO.ChangePasswordRequest;
import com.connectin.v2.DTO.UserUpdateDTO;
import com.connectin.v2.entity.User;
import com.connectin.v2.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.security.crypto.password.PasswordEncoder;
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

    public void changePassword(Long userId, ChangePasswordRequest request, PasswordEncoder passwordEncoder) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
            throw new RuntimeException("The current password is incorrect!");
        }
        if (!request.getNewPassword().equals(request.getConfirmation())) {
            throw new RuntimeException("The new password does not match the repeat!");
        }
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }

    @Transactional
    public void deleteUser(Long userId, boolean deleteContent){
        User user = userRepository.findById(userId).orElseThrow(()-> new RuntimeException("User not found"));

        if (deleteContent) {
            userRepository.delete(user);

        }else{

            user.setActive(false);
            user.setEmail("deleted" + userId + user.getEmail());
            userRepository.save(user);
        }
    }
}