package com.support.hub.dto;

import com.support.hub.model.user.Role;
import lombok.Data;

@Data
public class AdminUpdateUserRequest {
    private String username;
    private String password;
    private Role role;
    private Long agentId;
}