package com.connectin.v2.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.connectin.v2.DTO.PostRequest;
import com.connectin.v2.DTO.PostResponse;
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

    public Page<PostResponse> getAllPosts(int page, int perPage) {
        Pageable pageable = PageRequest.of(page - 1, perPage, Sort.by("createdAt").descending());

        return postRepository.findAll(pageable).map(post -> {
            PostResponse response = new PostResponse();
            response.setId(post.getId());
            response.setContent(post.getContent());
            response.setUserId(post.getUser().getId());
            response.setCreatedAt(post.getCreatedAt());
            return response;
        });
    }

    public PostResponse updatePost(PostRequest postRequest, Long id, String email) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Long userId = user.getId();
        Long postUserId = post.getUser().getId();

        if (userId.equals(postUserId)) {
            post.setContent(postRequest.getContent());
            post = postRepository.save(post);

            PostResponse postResponse = new PostResponse();
            postResponse.setId(post.getId());
            postResponse.setContent(post.getContent());
            postResponse.setUserId(post.getUser().getId());
            return postResponse;
        }

        throw new RuntimeException("Unauthorized");
    }

}
