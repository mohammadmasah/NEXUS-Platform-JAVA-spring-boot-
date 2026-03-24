package com.connectin.v2.dto;

import lombok.Data;

@Data
public class RegisterResponse {
    
    private String token;
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
}
