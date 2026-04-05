package com.connectin.v2.DTO;

import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class PostRequest {
    private Long id;
    private String content;
    private MultipartFile image;
}
