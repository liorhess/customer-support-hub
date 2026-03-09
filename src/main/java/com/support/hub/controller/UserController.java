package com.support.hub.controller;

import com.support.hub.dto.*;
import com.support.hub.model.user.Role;
import com.support.hub.model.user.User;
import com.support.hub.service.UserService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static com.support.hub.config.SecurityConstants.HAS_ANY_STAFF;
import static com.support.hub.config.SecurityConstants.HAS_ROLE_ADMIN;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/create-customer")
    @PreAuthorize(HAS_ANY_STAFF)
    public QueryUserResponse createCustomer(
            @Valid @RequestBody CustomerRegistrationRequest request,
            @AuthenticationPrincipal User currentUser) {

        Long finalAgentId = (currentUser.getRole() == Role.ADMIN && request.getAgentId() != null)
                ? request.getAgentId()
                : currentUser.getId();

        User newCustomer = userService.createCustomer(
                request.getUsername(),
                request.getPassword(),
                finalAgentId
        );

        return new QueryUserResponse(newCustomer);
    }

    @PostMapping("/create-staff")
    @PreAuthorize(HAS_ROLE_ADMIN)
    public QueryUserResponse createStaff(@Valid @RequestBody StaffRegistrationRequest request) {
        User newStaff = userService.createStaffUser(
                request.getUsername(),
                request.getPassword(),
                request.getRole()
        );
        return new QueryUserResponse(newStaff);
    }

    @PutMapping("/update-my-profile")
    @PreAuthorize("isAuthenticated()")
    public QueryUserResponse updateMyProfile(@AuthenticationPrincipal User currentUser,
                                             @Valid @RequestBody UpdateProfileRequest dto) {
        return new QueryUserResponse(userService.updateSelf(currentUser.getId(), dto));
    }

    @PutMapping("/admin-update-other-profile/{id}")
    @PreAuthorize(HAS_ROLE_ADMIN)
    public QueryUserResponse adminUpdateOtherProfile(@PathVariable Long id,
                                                     @Valid @RequestBody AdminUpdateUserRequest dto) {
        return new QueryUserResponse(userService.adminUpdateUser(id, dto));
    }

    @GetMapping("/get-my-profile")
    @PreAuthorize("isAuthenticated()")
    public QueryUserResponse getMyProfile(@AuthenticationPrincipal User currentUser) {
        return new QueryUserResponse(currentUser);
    }

    @GetMapping("/get-customers")
    @PreAuthorize(HAS_ANY_STAFF)
    public List<QueryUserResponse> getCustomers(
            @AuthenticationPrincipal User currentUser,
            @RequestParam(required = false) Long agentId) {

        Long idToFilter = agentId;

        if (currentUser.getRole() == Role.AGENT) {
            idToFilter = currentUser.getId();
        }

        return userService.getCustomersForManager(currentUser, idToFilter).stream()
                .map(QueryUserResponse::new)
                .collect(Collectors.toList());
    }
}