package com.connectin.v2.service;

import java.util.Optional;

import org.springframework.security.core.userdetails.User;

import com.connectin.v2.dto.PostRequest;
import com.connectin.v2.dto.PostResponse;
import com.connectin.v2.entity.Post;
import com.connectin.v2.repository.PostRepository;
import com.connectin.v2.repository.UserRepository;

public class PostService {
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    PostService(PostRepository postRepository, UserRepository userRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    public PostResponse createPost(PostRequest postRequest, String email) {
        Post post = new Post();
        Optional<com.connectin.v2.entity.User> user = userRepository.findByEmail(email);
        post.setContent(postRequest.getContent());

        post = postRepository.save(post);

        PostResponse postResponse = new PostResponse();
        postResponse.setContent(post.getContent());
        return postResponse;
    }
}
