package com.connectin.v2.DTO;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class PostResponse {
    private Long id;
    private String content;
    private String image;
    private UserSummary user;

    @JsonProperty("likes_count")
    private Long likesCount;

    @JsonProperty("liked_by_user")
    private boolean likedByUser;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @JsonProperty("created_at")
    private LocalDateTime createdAt;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @JsonProperty("updated_at")
    private LocalDateTime updatedAt;
}
