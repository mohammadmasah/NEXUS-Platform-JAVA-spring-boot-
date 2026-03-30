package com.connectin.v2.controller;

import com.connectin.v2.DTO.UserDTO;
import com.connectin.v2.DTO.UserUpdateDTO;
import com.connectin.v2.entity.User;
import com.connectin.v2.repository.UserRepository;
import com.connectin.v2.service.UserService;

import org.springframework.security.core.Authentication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/me")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;
    private final UserRepository userRepository;

    public UserController(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public ResponseEntity<?> getMyProfile(Authentication authentication) {

        String email = authentication.getName();
        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("user not found"));


        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setFirst_name(user.getFirstName());
        dto.setLast_name(user.getLastName());
        dto.setEmail(user.getEmail());

        return ResponseEntity.ok(Map.of("user", dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id).orElse(null);

        if (user == null) {
            return ResponseEntity.notFound().build();
        }

        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setFirst_name(user.getFirstName());
        dto.setLast_name(user.getLastName());
        dto.setEmail(user.getEmail());

        return ResponseEntity.ok(Map.of("user", dto));
    }

    @PostMapping
    public ResponseEntity<?> updateProfile(@ModelAttribute UserUpdateDTO updateDto, Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("user font found"));

        User updatedUser = userService.updateUser(user.getId(), updateDto);

        UserDTO dto = new UserDTO();
        dto.setId(updatedUser.getId());
        dto.setFirst_name(updatedUser.getFirstName());
        dto.setLast_name(updatedUser.getLastName());
        dto.setEmail(updatedUser.getEmail());

        return ResponseEntity.ok(Map.of("user", dto));
    }
}
