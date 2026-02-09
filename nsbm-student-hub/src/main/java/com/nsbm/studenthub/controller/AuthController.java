package com.nsbm.studenthub.controller;

import com.nsbm.studenthub.dto.RegisterRequest;
import com.nsbm.studenthub.entity.AppUser;
import com.nsbm.studenthub.entity.Role;
import com.nsbm.studenthub.exception.ValidationException;
import com.nsbm.studenthub.repository.RoleRepository;
import com.nsbm.studenthub.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepo;
    private final RoleRepository roleRepo;
    private final PasswordEncoder encoder;

    @PostMapping("/register")
    public String register(@Valid @RequestBody RegisterRequest req) {

        if (userRepo.existsByUsername(req.getUsername())) {
            throw new ValidationException("Username already exists");
        }

        Role userRole = roleRepo.findByName("ROLE_USER")
                .orElseThrow(() -> new ValidationException("ROLE_USER not found in DB"));

        AppUser u = AppUser.builder()
                .username(req.getUsername())
                .password(encoder.encode(req.getPassword()))
                .build();

        u.getRoles().add(userRole);
        userRepo.save(u);

        return "Registered successfully";
    }
}
