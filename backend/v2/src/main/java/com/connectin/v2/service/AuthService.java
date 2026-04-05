package com.connectin.v2.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.connectin.v2.repository.UserRepository;
import com.connectin.v2.security.JwtUtil;
import com.connectin.v2.DTO.LoginRequest;
import com.connectin.v2.DTO.LoginResponse;
import com.connectin.v2.DTO.RegisterRequest;
import com.connectin.v2.DTO.RegisterResponse;
import com.connectin.v2.entity.User;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    // Register user
    public RegisterResponse register(RegisterRequest registerRequest) {
        User user = new User();
        user.setEmail(registerRequest.getEmail());
        user.setFirstName(registerRequest.getFirstName());
        user.setLastName(registerRequest.getLastName());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));

        user = userRepository.save(user);

        String token = jwtUtil.generateToken(user.getEmail());

        RegisterResponse registerResponse = new RegisterResponse();
        registerResponse.setToken(token);
        registerResponse.setId(user.getId());
        registerResponse.setEmail(user.getEmail());
        registerResponse.setFirstName(user.getFirstName());
        registerResponse.setLastName(user.getLastName());
        return registerResponse;
    }

    // Login user
    public LoginResponse login(LoginRequest loginRequest) {


        
        // Find user by email
        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // If password is not correct throw error
        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        // Create token
        String token = jwtUtil.generateToken(user.getEmail());

        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setToken(token);
        loginResponse.setId(user.getId());
        loginResponse.setEmail(user.getEmail());
        loginResponse.setFirstName(user.getFirstName());
        loginResponse.setLastName(user.getLastName());
        return loginResponse;

    }
}
