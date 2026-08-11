package com.fruitguard.controller;

import com.fruitguard.dto.DetectionDtos;
import com.fruitguard.entity.User;
import com.fruitguard.service.AuthService;
import com.fruitguard.service.DetectionService;

import jakarta.validation.Valid;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/detections")
public class DetectionController {

    private final DetectionService detectionService;
    private final AuthService authService;

    public DetectionController(
            DetectionService detectionService,
            AuthService authService
    ) {
        this.detectionService =
                detectionService;

        this.authService =
                authService;
    }

    @PostMapping
    public DetectionDtos.DetectionResponse create(
            Authentication authentication,

            @Valid
            @RequestBody
            DetectionDtos.CreateDetectionRequest request
    ) {

        User user =
                authService.requireUser(
                        authentication.getName()
                );

        return detectionService.create(
                user,
                request
        );
    }

    @GetMapping
    public List<DetectionDtos.DetectionResponse>
    list(
            Authentication authentication
    ) {

        User user =
                authService.requireUser(
                        authentication.getName()
                );

        return detectionService.list(
                user
        );
    }

    @GetMapping("/{id}")
    public DetectionDtos.DetectionResponse get(
            Authentication authentication,

            @PathVariable UUID id
    ) {

        User user =
                authService.requireUser(
                        authentication.getName()
                );

        return detectionService.get(
                user,
                id
        );
    }

    @DeleteMapping("/{id}")
    public void delete(
            Authentication authentication,

            @PathVariable UUID id
    ) {

        User user =
                authService.requireUser(
                        authentication.getName()
                );

        detectionService.delete(
                user,
                id
        );
    }
}