package com.connectin.v2.repository;

import com.connectin.v2.entity.Comments;
import com.connectin.v2.entity.Post;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CommentRepository extends JpaRepository<Comments, Long> {
    List<Comments> findByPost(Post post);
}
