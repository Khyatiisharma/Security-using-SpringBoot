package com.example.demo.user;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.demo.repository.Usrepository;

@Component
public class DefaultUserInitializer {

    @Bean
    public CommandLineRunner createDefaultUser(Usrepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Check if user 'harsh' already exists
            if (userRepository.findByUsername("harsh").isEmpty()) {
                Us user = new Us();
                user.setUsername("harsh");
                user.setPassword(passwordEncoder.encode("harsh"));

                userRepository.save(user);

                System.out.println("✅ Default user 'harsh' created successfully!");
                System.out.println("Username: harsh");
                System.out.println("Password: harsh");
            } else {
                System.out.println("ℹ️ User 'harsh' already exists — skipping creation.");
            }
        };
    }
}
