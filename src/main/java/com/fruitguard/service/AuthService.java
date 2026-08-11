package com.fruitguard.service;

import com.fruitguard.dto.AuthDtos;
import com.fruitguard.entity.User;
import com.fruitguard.repository.DetectionRepository;
import com.fruitguard.repository.UserRepository;
import com.fruitguard.security.JwtService;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final DetectionRepository detectionRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            UserRepository userRepository,
            DetectionRepository detectionRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.userRepository = userRepository;
        this.detectionRepository = detectionRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AuthDtos.AuthResponse signup(
            AuthDtos.SignupRequest request
    ) {

        String email = request.email()
                .trim()
                .toLowerCase();

        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "An account with this email already exists."
            );
        }

        User user = new User();

        user.setName(
                request.name().trim()
        );

        user.setEmail(email);

        user.setPasswordHash(
                passwordEncoder.encode(
                        request.password()
                )
        );

        userRepository.save(user);

        String token =
                jwtService.generateToken(
                        user.getEmail()
                );

        return new AuthDtos.AuthResponse(
                token,
                toUserResponse(user)
        );
    }

    public AuthDtos.AuthResponse login(
            AuthDtos.LoginRequest request
    ) {

        String email = request.email()
                .trim()
                .toLowerCase();

        User user = userRepository
                .findByEmailIgnoreCase(email)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.UNAUTHORIZED,
                                "Invalid email or password."
                        )
                );

        if (!passwordEncoder.matches(
                request.password(),
                user.getPasswordHash()
        )) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Invalid email or password."
            );
        }

        String token =
                jwtService.generateToken(
                        user.getEmail()
                );

        return new AuthDtos.AuthResponse(
                token,
                toUserResponse(user)
        );
    }

    public AuthDtos.UserResponse me(
            String email
    ) {

        User user = userRepository
                .findByEmailIgnoreCase(email)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.UNAUTHORIZED,
                                "User account no longer exists."
                        )
                );

        return toUserResponse(user);
    }

    public User requireUser(
            String email
    ) {

        return userRepository
                .findByEmailIgnoreCase(email)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.UNAUTHORIZED,
                                "Authenticated user was not found."
                        )
                );
    }

    private AuthDtos.UserResponse toUserResponse(
            User user
    ) {

        long totalDetections =
                detectionRepository.countByUser(user);

        return new AuthDtos.UserResponse(
                user.getId(),
                user.getEmail(),
                user.getName(),
                user.getCreatedAt(),
                totalDetections
        );
    }
}