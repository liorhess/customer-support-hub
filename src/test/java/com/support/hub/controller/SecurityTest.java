package com.support.hub.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class SecurityTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @WithMockUser(roles = "CUSTOMER")
    public void customerCannotCreateStaff() throws Exception {
        mockMvc.perform(post("/api/users/create-staff")
                        .contentType("application/json")
                        .content("{\"username\":\"hacker\", \"password\":\"123456\", \"role\":\"ADMIN\"}"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "AGENT")
    public void agentCannotCreateStaff() throws Exception {
        mockMvc.perform(post("/api/users/create-staff")
                        .contentType("application/json")
                        .content("{\"username\":\"hacker\", \"password\":\"123456\", \"role\":\"ADMIN\"}"))
                .andExpect(status().isForbidden());
    }

    @Test
    public void unauthenticatedUserCannotAccessProtectedEndpoint() throws Exception {
        mockMvc.perform(get("/api/users/get-my-profile"))
                .andExpect(status().isForbidden());
    }

    @Test
    public void loginEndpointIsAccessibleWithoutAuth() throws Exception {
        mockMvc.perform(post("/api/auth/login")
                        .contentType("application/json")
                        .content("{\"username\":\"test\", \"password\":\"test\"}"))
                .andExpect(status().isBadRequest());
    }
}