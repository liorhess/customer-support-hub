package com.support.hub.service;

import com.support.hub.dto.AdminUpdateUserRequest;
import com.support.hub.dto.UpdateProfileRequest;
import com.support.hub.model.user.Role;
import com.support.hub.model.user.User;
import com.support.hub.repository.UserRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
    }



    @Transactional
    public User updateSelf(Long userId, UpdateProfileRequest dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (dto.getUsername() != null) user.setUsername(dto.getUsername());
        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
        }
        return userRepository.save(user);
    }

    @Transactional
    public User adminUpdateUser(Long targetUserId, AdminUpdateUserRequest dto) {
        User user = userRepository.findById(targetUserId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (dto.getUsername() != null) user.setUsername(dto.getUsername());
        if (dto.getRole() != null) user.setRole(dto.getRole());

        if (dto.getAgentId() != null) {
            User newAgent = userRepository.findById(dto.getAgentId())
                    .orElseThrow(() -> new RuntimeException("New Agent not found"));
            user.setAgent(newAgent);
        }

        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
        }
        return userRepository.save(user);
    }

    public User getProfile(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public List<User> getCustomersForManager(User currentUser, Long targetAgentId) {
        if (currentUser.getRole() == Role.ADMIN) {
            if (targetAgentId != null) {
                return userRepository.findByAgentId(targetAgentId);
            }
            return userRepository.findByRole(Role.CUSTOMER);
        }

        if (currentUser.getRole() == Role.AGENT) {
            return userRepository.findByAgentId(currentUser.getId());
        }

        throw new AccessDeniedException("Not authorized");
    }

    @Transactional
    public User createCustomer(String username, String password, Long assignedAgentId) {
        if (userRepository.findByUsername(username).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        User agent = userRepository.findById(assignedAgentId)
                .orElseThrow(() -> new RuntimeException("Agent not found"));

        User customer = new User();
        customer.setUsername(username);
        customer.setPassword(passwordEncoder.encode(password));
        customer.setRole(Role.CUSTOMER);
        customer.setAgent(agent);

        return userRepository.save(customer);
    }

    @Transactional
    public User createStaffUser(String username, String password, Role role) {
        if (userRepository.findByUsername(username).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        User staff = new User();
        staff.setUsername(username);
        staff.setPassword(passwordEncoder.encode(password));
        staff.setRole(role);

        return userRepository.save(staff);
    }
}