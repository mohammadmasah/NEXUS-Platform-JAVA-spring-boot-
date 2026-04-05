package com.connectin.v2.repository;

import com.connectin.v2.entity.Like;
import com.connectin.v2.entity.Post;
import com.connectin.v2.entity.User;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LikeRepository extends JpaRepository<Like, Long> {
    Optional<Like> findByUserAndPost(User user, Post post);
    Long countByPost(Post post);
}
