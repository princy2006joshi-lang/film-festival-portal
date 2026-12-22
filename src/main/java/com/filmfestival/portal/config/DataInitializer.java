
package com.filmfestival.portal.config;

import com.filmfestival.portal.model.Role;
import com.filmfestival.portal.model.User;
import com.filmfestival.portal.repository.UserRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Value("${app.bootstrap.organizer-email:}")
    private String organizerEmail;

    @Value("${app.bootstrap.organizer-password:}")
    private String organizerPassword;

    @Value("${app.bootstrap.organizer-name:Festival Organizer}")
    private String organizerName;

    @Bean
    CommandLineRunner initializeOrganizer(
            UserRepository repository,
            PasswordEncoder encoder) {

        return args -> {

            if (organizerEmail.isBlank() ||
                    organizerPassword.isBlank()) {
                return;
            }

            if (organizerPassword.length() < 12) {
                throw new IllegalStateException(
                    "Bootstrap organizer password must have at least 12 characters"
                );
            }

            String email = organizerEmail.trim().toLowerCase();

            if (repository.existsByEmail(email)) {
                return;
            }

            User organizer = new User();

            organizer.setFullName(organizerName);
            organizer.setEmail(email);
            organizer.setPassword(
                encoder.encode(organizerPassword)
            );
            organizer.setRole(Role.ORGANIZER);

            repository.save(organizer);
        };
    }
}
