package com.connectin.v2.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.connectin.v2.DTO.LikeResponse;
import com.connectin.v2.service.LikeService;

@RestController
@RequestMapping("/api")
public class LikeController {

    private final LikeService likeService;

    LikeController(LikeService likeService) {
        this.likeService = likeService;
    }

    @PostMapping("/posts/{id}/like")
    public ResponseEntity<LikeResponse> toggleLike(@PathVariable Long id) {
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        LikeResponse response = likeService.toggleLike(id, email);
        return ResponseEntity.ok(response);
    }
}
