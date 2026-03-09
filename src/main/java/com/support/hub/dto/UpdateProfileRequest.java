package com.support.hub.dto;

import lombok.Data;

@Data
public class UpdateProfileRequest {
    private String username;
    private String password;
}