package com.connectin.v2.dto;

import lombok.Data;

@Data
public class PostRequest {
    private Long id;
    private String content;
    // private MultipartFile image;
}
