package com.connectin.v2.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.connectin.v2.DTO.LikeResponse;
import com.connectin.v2.entity.Like;
import com.connectin.v2.entity.Post;
import com.connectin.v2.entity.User;
import com.connectin.v2.repository.LikeRepository;
import com.connectin.v2.repository.PostRepository;
import com.connectin.v2.repository.UserRepository;

@Service
public class LikeService {
    private final UserRepository userRepository;
    private final PostRepository postRepository;
    private final LikeRepository likeRepository;

    LikeService(UserRepository userRepository, PostRepository postRepository, LikeRepository likeRepository) {
        this.userRepository = userRepository;
        this.postRepository = postRepository;
        this.likeRepository = likeRepository;
    }

    public LikeResponse toggleLike(Long postId, String email) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Optional<Like> existingLike = likeRepository.findByUserAndPost(user, post);

        boolean liked;

        if (existingLike.isPresent()) {
            likeRepository.delete(existingLike.get());
            liked = false;
        } else {
            Like like = new Like();
            like.setPost(post);
            like.setUser(user);
            likeRepository.save(like);
            liked = true;
        }

        LikeResponse response = new LikeResponse();
        response.setLikeCount(likeRepository.countByPost(post));
        response.setLiked(liked);
        return response;
    }

}
