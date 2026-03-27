package com.connectin.v2.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class PostResponse {
    private Long id;
    private String content;
    // private String image;
    private long userId;
    private LocalDateTime createdAt;
}
