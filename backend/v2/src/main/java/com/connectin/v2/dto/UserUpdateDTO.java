package com.connectin.v2.DTO;

import lombok.Data;

@Data
public class UserUpdateDTO {
    private String firstName;
    private String lastName;
    private String email;
    private String avatarUrl;
}
