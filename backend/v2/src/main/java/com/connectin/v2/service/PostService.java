package com.connectin.v2.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.connectin.v2.dto.PostRequest;
import com.connectin.v2.dto.PostResponse;
import com.connectin.v2.entity.Post;
import com.connectin.v2.entity.User;
import com.connectin.v2.repository.PostRepository;
import com.connectin.v2.repository.UserRepository;

@Service
public class PostService {
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    PostService(PostRepository postRepository, UserRepository userRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    public PostResponse createPost(PostRequest postRequest, String email) {
        Post post = new Post();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        post.setContent(postRequest.getContent());
        post.setUser(user);

        post = postRepository.save(post);

        PostResponse postResponse = new PostResponse();
        postResponse.setId(post.getId());
        postResponse.setContent(post.getContent());
        postResponse.setUserId(user.getId());
        postResponse.setCreatedAt(post.getCreatedAt());
        return postResponse;
    }

    public List<PostResponse> getAllPosts(PostRequest postRequest) {
        List<Post> posts = postRepository.findAll();
        List<PostResponse> postResponse = new ArrayList<>();

        for (Post post : posts) {
            PostResponse response = new PostResponse();
            response.setId(post.getId());
            response.setContent(post.getContent());
            response.setUserId(post.getUser().getId());
            response.setCreatedAt(post.getCreatedAt());

            postResponse.add(response);
        }

        return postResponse;


    }
}
