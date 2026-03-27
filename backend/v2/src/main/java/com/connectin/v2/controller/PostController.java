package com.connectin.v2.controller;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.connectin.v2.dto.PostRequest;
import com.connectin.v2.dto.PostResponse;
import com.connectin.v2.service.PostService;

@RestController
@RequestMapping("/api")
public class PostController {

    private final PostService postService;

    PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping("/posts")
    public ResponseEntity<PostResponse> createPost(@ModelAttribute PostRequest postRequest) {
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        PostResponse response = postService.createPost(postRequest, email);
        return ResponseEntity.status(201).body(response);
    }

    @GetMapping("/posts")
    public ResponseEntity<List<PostResponse>> getAllPosts(PostRequest postRequest) {
        List<PostResponse> response = postService.getAllPosts(postRequest);
        return ResponseEntity.status(201).body(response);  
    }
    
}
