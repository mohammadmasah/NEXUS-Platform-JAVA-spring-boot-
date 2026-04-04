package com.connectin.v2.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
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
    public ResponseEntity<CommentResponse> createComent(@RequestBody CommentRequest commentRequest,
            @PathVariable Long id) {
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        CommentResponse response = commentService.createComment(commentRequest, email, id);
        return ResponseEntity.status(201).body(response);
    }

    @PutMapping("comments/{id}")
    public ResponseEntity<CommentResponse> updateComment(@PathVariable Long id,
            @RequestBody CommentRequest commentRequest) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        CommentResponse response = commentService.updateComment(commentRequest, email, id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("comments/{id}")
    public ResponseEntity<CommentResponse> deleteComment(@PathVariable Long id, Principal principal) {
        commentService.deleteComment(id, principal.getName());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("posts/{id}/comments")
    public ResponseEntity<List<CommentResponse>> getComments(@PathVariable Long id) {
        return ResponseEntity.ok(commentService.getComments(id));
    }
}
