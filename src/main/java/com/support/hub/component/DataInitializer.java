package com.support.hub.component;

import com.support.hub.model.user.Role;
import com.support.hub.model.user.User;
import com.support.hub.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${support.hub.defaultadmin.username}")
    private String defaultAdminUsername;

    @Value("${support.hub.defaultadmin.password}")
    private String defaultAdminPassword;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.findByUsername(defaultAdminUsername).isEmpty()) {
            User defaultAdmin = new User();
            defaultAdmin.setUsername(defaultAdminUsername);
            defaultAdmin.setPassword(passwordEncoder.encode(defaultAdminPassword));
            defaultAdmin.setRole(Role.ADMIN);
            userRepository.save(defaultAdmin);
            System.out.println("Admin user created: " + defaultAdminUsername + " / " + defaultAdminPassword);
        }
    }
}