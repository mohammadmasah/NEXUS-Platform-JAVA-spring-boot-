package com.connectin.v2.dto;

import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class PostRequest {
    private String content;
    private MultipartFile image;
}
