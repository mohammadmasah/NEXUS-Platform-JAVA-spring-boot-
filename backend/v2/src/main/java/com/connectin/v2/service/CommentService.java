package com.connectin.v2.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.connectin.v2.entity.User;

import com.connectin.v2.DTO.CommentRequest;
import com.connectin.v2.DTO.CommentResponse;
import com.connectin.v2.DTO.UserSummary;
import com.connectin.v2.entity.Comments;
import com.connectin.v2.entity.Post;
import com.connectin.v2.repository.CommentRepository;
import com.connectin.v2.repository.PostRepository;
import com.connectin.v2.repository.UserRepository;

@Service
public class CommentService {
    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    CommentService(CommentRepository commentRepository, UserRepository userRepository, PostRepository postRepository) {
        this.commentRepository = commentRepository;
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    // Create coment
    public CommentResponse createComment(CommentRequest commentRequest, String email, Long id) {
        Comments comment = new Comments();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException(("User not found")));
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        UserSummary userSummary = new UserSummary();
        userSummary.setId(user.getId());
        userSummary.setFirstName(user.getFirstName());
        userSummary.setLastName(user.getLastName());
        userSummary.setAvatar(user.getAvatar());

        comment.setContent(commentRequest.getContent());
        comment.setPost(post);
        comment.setUser(user);

        comment = commentRepository.save(comment);

        CommentResponse response = new CommentResponse();
        response.setId(comment.getId());
        response.setContent(comment.getContent());
        response.setCreatedAt(comment.getCreatedAt());
        response.setUpdatedAt(comment.getUpdatedAt());
        response.setUser(userSummary);

        return response;
    }

    // Update comment
    public CommentResponse updateComment(CommentRequest commentRequest, String email, Long id) {
        Comments comment = commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found"));
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserSummary userSummary = new UserSummary();
        userSummary.setId(user.getId());
        userSummary.setFirstName(user.getFirstName());
        userSummary.setLastName(user.getLastName());
        userSummary.setAvatar(user.getAvatar());

        if (comment.getUser().getId().equals(user.getId())) {
            comment.setContent(commentRequest.getContent());

            comment = commentRepository.save(comment);

            CommentResponse response = new CommentResponse();
            response.setId(comment.getId());
            response.setContent(comment.getContent());
            response.setCreatedAt(comment.getCreatedAt());
            response.setUpdatedAt(comment.getUpdatedAt());
            response.setUser(userSummary);
            return response;
        }

        throw new RuntimeException("Unauthorized");

    }

    // Delete comment
    public Comments deleteComment(Long id, String email) {
        Comments comment = commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found"));
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getId().equals(comment.getUser().getId())) {
            commentRepository.delete(comment);
            return comment;
        }

        throw new RuntimeException("Unothorized");
    }

    // Get comments
    public List<CommentResponse> getComments(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        return commentRepository.findByPost(post).stream()
        .map(comment -> {
            UserSummary userSummary = new UserSummary();
            userSummary.setId(comment.getUser().getId());
            userSummary.setFirstName(comment.getUser().getFirstName());
            userSummary.setLastName(comment.getUser().getLastName());
            userSummary.setAvatar(comment.getUser().getAvatar());

            CommentResponse commentResponse = new CommentResponse();
            commentResponse.setId(comment.getId());
            commentResponse.setContent(comment.getContent());
            commentResponse.setCreatedAt(comment.getCreatedAt());
            commentResponse.setUpdatedAt(comment.getUpdatedAt());
            commentResponse.setUser(userSummary);
            return commentResponse;
        })
        .toList();

    }

}
