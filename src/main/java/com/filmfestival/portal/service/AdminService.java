
package com.filmfestival.portal.service;

import com.filmfestival.portal.dto.CreateUserRequest;
import com.filmfestival.portal.model.Role;
import com.filmfestival.portal.model.User;
import com.filmfestival.portal.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User createReviewer(CreateUserRequest request) {

        String email = request.email().trim().toLowerCase();

        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                "Email already registered"
            );
        }

        User reviewer = new User();

        reviewer.setFullName(request.fullName().trim());
        reviewer.setEmail(email);
        reviewer.setPassword(
            passwordEncoder.encode(request.password())
        );
        reviewer.setRole(Role.REVIEWER);

        return userRepository.save(reviewer);
    }
}
