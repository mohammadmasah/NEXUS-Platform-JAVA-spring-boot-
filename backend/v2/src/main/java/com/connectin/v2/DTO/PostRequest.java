package com.connectin.v2.DTO;

import lombok.Data;

@Data
public class PostRequest {
    private Long id;
    private String content;
    // private MultipartFile image;
}
