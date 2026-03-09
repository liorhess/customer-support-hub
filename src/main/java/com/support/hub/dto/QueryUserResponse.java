package com.support.hub.dto;

import com.support.hub.model.user.Role;
import com.support.hub.model.user.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QueryUserResponse {
    private Long id;
    private String username;
    private Role role;

    private Long agentId;

    public QueryUserResponse(User user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.role = user.getRole();

        if (user.getAgent() != null) {
            this.agentId = user.getAgent().getId();
        }
    }
}