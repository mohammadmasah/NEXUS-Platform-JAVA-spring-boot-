package com.connectin.v2.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.connectin.v2.DTO.CommentRequest;
import com.connectin.v2.DTO.CommentResponse;
import com.connectin.v2.service.CommentService;

@RestController
@RequestMapping("/api")
public class CommentController {
    private final CommentService commentService;

    CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("posts/{id}/comments")
    public ResponseEntity<CommentResponse> createComent(@ModelAttribute CommentRequest commentRequest, @PathVariable Long id) {
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();
        
        CommentResponse response = commentService.createComment(commentRequest, email, id);
        return ResponseEntity.status(201).body(response);
    }
}
