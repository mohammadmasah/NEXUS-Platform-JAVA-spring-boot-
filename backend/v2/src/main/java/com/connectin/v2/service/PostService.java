package com.connectin.v2.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.connectin.v2.DTO.PostRequest;
import com.connectin.v2.DTO.PostResponse;
import com.connectin.v2.DTO.UserSummary;
import com.connectin.v2.entity.Post;
import com.connectin.v2.entity.User;
import com.connectin.v2.repository.LikeRepository;
import com.connectin.v2.repository.PostRepository;
import com.connectin.v2.repository.UserRepository;

@Service
public class PostService {
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final LikeRepository likeRepository;

    @Value("${app.upload.dir}")
    private String uploadDir;

    @Value("${app.base-url}")
    private String baseUrl;

    private String builImageUrl(String fileName) {
        if (fileName == null || fileName.isEmpty())
            return null;
        return baseUrl + "/uploads/" + fileName;
    }

    PostService(PostRepository postRepository, UserRepository userRepository, LikeRepository likeRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.likeRepository = likeRepository;
    }

    // Create post
    public PostResponse createPost(PostRequest postRequest, String email) throws IOException {
        Post post = new Post();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        post.setContent(postRequest.getContent());
        post.setUser(user);

        if (postRequest.getImage() != null && !postRequest.getImage().isEmpty()) {
            String fileName = UUID.randomUUID() + "_" + postRequest.getImage().getOriginalFilename();
            Path uploadPath = Paths.get(uploadDir);
            Files.createDirectories(uploadPath);
            Files.copy(postRequest.getImage().getInputStream(), uploadPath.resolve(fileName));
            post.setImage(fileName);
        }

        post = postRepository.save(post);

        PostResponse postResponse = new PostResponse();
        postResponse.setId(post.getId());
        postResponse.setContent(post.getContent());
        postResponse.setImage(builImageUrl(post.getImage()));
        postResponse.setCreatedAt(post.getCreatedAt());
        postResponse.setUpdatedAt(post.getUpdatedAt());
        postResponse.setLikesCount(likeRepository.countByPost(post));
        return postResponse;
    }

    // Get posts
    public Page<PostResponse> getAllPosts(int page, int perPage, String email) {
        Pageable pageable = PageRequest.of(page - 1, perPage, Sort.by("createdAt").descending());

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return postRepository.findAll(pageable).map(post -> {

            UserSummary userSummary = new UserSummary();
            userSummary.setId(post.getUser().getId());
            userSummary.setFirstName(post.getUser().getFirstName());
            userSummary.setLastName(post.getUser().getLastName());
            userSummary.setAvatar(post.getUser().getAvatar());

            PostResponse response = new PostResponse();
            response.setId(post.getId());
            response.setContent(post.getContent());
            response.setImage(builImageUrl(post.getImage()));
            response.setUser(userSummary);
            response.setCreatedAt(post.getCreatedAt());
            response.setUpdatedAt(post.getUpdatedAt());
            response.setLikesCount(likeRepository.countByPost(post));
            response.setLikedByUser(likeRepository.findByUserAndPost(user, post).isPresent());
            return response;
        });
    }

    // Update post
    public PostResponse updatePost(PostRequest postRequest, Long id, String email) throws IOException {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Long userId = user.getId();
        Long postUserId = post.getUser().getId();

        if (userId.equals(postUserId)) {
            post.setContent(postRequest.getContent());

            if (postRequest.getImage() != null) {
                String fileName = UUID.randomUUID() + "_" + postRequest.getImage().getOriginalFilename();
                Path uploadPath = Paths.get(uploadDir);
                Files.createDirectories(uploadPath);
                Files.copy(postRequest.getImage().getInputStream(), uploadPath.resolve(fileName));
                post.setImage(fileName);
            }

            post = postRepository.save(post);

            PostResponse postResponse = new PostResponse();
            postResponse.setId(post.getId());
            postResponse.setContent(post.getContent());
            postResponse.setImage(builImageUrl(post.getImage()));
            postResponse.setUpdatedAt(post.getUpdatedAt());
            return postResponse;
        }

        throw new RuntimeException("Unauthorized");
    }

    // Delete post
    public Post deletePost(Long id, String email) throws IOException {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not foud"));
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getId().equals(post.getUser().getId())) {
            if (post.getImage() != null) {
                Path imagePath = Paths.get(uploadDir).resolve(post.getImage());
                Files.deleteIfExists(imagePath);
            }
            postRepository.delete(post);
            return post;
        }

        throw new RuntimeException("Unothorized");
    }

}
