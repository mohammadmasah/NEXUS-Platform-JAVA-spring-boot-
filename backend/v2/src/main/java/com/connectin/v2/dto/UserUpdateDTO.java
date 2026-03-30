package com.connectin.v2.DTO;

import lombok.Data;

@Data
public class UserUpdateDTO {
    private String first_name;
    private String last_name;
    private String email;
    private String avatarUrl;
}
