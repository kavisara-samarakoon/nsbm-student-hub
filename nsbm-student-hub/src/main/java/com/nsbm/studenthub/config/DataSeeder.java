package com.nsbm.studenthub.config;

import com.nsbm.studenthub.entity.AppUser;
import com.nsbm.studenthub.entity.Role;
import com.nsbm.studenthub.repository.RoleRepository;
import com.nsbm.studenthub.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seed(RoleRepository roleRepo, UserRepository userRepo, PasswordEncoder encoder) {
        return args -> {

            Role adminRole = roleRepo.findByName("ROLE_ADMIN")
                    .orElseGet(() -> roleRepo.save(Role.builder().name("ROLE_ADMIN").build()));

            Role userRole = roleRepo.findByName("ROLE_USER")
                    .orElseGet(() -> roleRepo.save(Role.builder().name("ROLE_USER").build()));

            if (!userRepo.existsByUsername("admin")) {
                AppUser admin = AppUser.builder()
                        .username("admin")
                        .password(encoder.encode("admin123"))
                        .build();

                admin.getRoles().add(adminRole);
                admin.getRoles().add(userRole);
                userRepo.save(admin);
            }
        };
    }
}
