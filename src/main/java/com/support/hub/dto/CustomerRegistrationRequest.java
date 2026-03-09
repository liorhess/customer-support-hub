package com.support.hub.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class CustomerRegistrationRequest extends BaseUserRequest {
    private Long agentId;
}