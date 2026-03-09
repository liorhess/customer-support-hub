package com.support.hub.repository;

import com.support.hub.model.user.User;
import com.support.hub.model.user.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    List<User> findByAgentId(Long agentId);
    List<User> findByRole(Role role);

}