package com.connectin.v2.controller;

import java.io.IOException;
import java.security.Principal;
import java.util.HashMap;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.connectin.v2.DTO.PostRequest;
import com.connectin.v2.DTO.PostResponse;
import com.connectin.v2.service.PostService;
import com.connectin.v2.service.UserService;

@RestController
@RequestMapping("/api")
public class PostController {

    private final PostService postService;
    private final UserService userService;

    PostController(PostService postService, UserService userService) {
        this.postService = postService;
        this.userService = userService;
    }

    @PostMapping("/posts")
    public ResponseEntity<PostResponse> createPost(@ModelAttribute PostRequest postRequest) throws IOException {
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        PostResponse response = postService.createPost(postRequest, email);
        return ResponseEntity.status(201).body(response);
    }

    @GetMapping("/posts")
    public ResponseEntity<?> getAllPosts(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "3") int perPage) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();
                
        Page<PostResponse> result = postService.getAllPosts(page, perPage, email);

        Map<String, Object> response = new HashMap<>();
        response.put("data", result.getContent());
        response.put("current_page", page);
        response.put("last_page", result.getTotalPages());
        response.put("total", result.getTotalPages());

        return ResponseEntity.ok(response);

    }

    @PutMapping("/posts/{id}")
    public ResponseEntity<PostResponse> updatePost(@PathVariable Long id, @ModelAttribute PostRequest postRequest)
            throws IOException {
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        PostResponse response = postService.updatePost(postRequest, id, email);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/posts/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Long id, Principal principal) throws IOException {
        postService.deletePost(id, principal.getName());
        return ResponseEntity.noContent().build();
    }

}
