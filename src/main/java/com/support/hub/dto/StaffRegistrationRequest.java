package com.support.hub.dto;

import com.support.hub.model.user.Role;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class StaffRegistrationRequest extends BaseUserRequest{
    @NotNull(message = "Role is required")
    private Role role;
}