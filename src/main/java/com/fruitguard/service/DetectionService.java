package com.fruitguard.service;

import com.fruitguard.dto.DetectionDtos;
import com.fruitguard.entity.Detection;
import com.fruitguard.entity.User;
import com.fruitguard.repository.DetectionRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class DetectionService {

    private final DetectionRepository repository;

    public DetectionService(
            DetectionRepository repository
    ) {
        this.repository =
                repository;
    }

    public DetectionDtos.DetectionResponse
    create(
            User user,
            DetectionDtos.CreateDetectionRequest request
    ) {

        Detection detection =
                new Detection();

        detection.setUser(user);

        detection.setDisease(
                request.result().trim()
        );

        detection.setSeverity(
                request.severity().trim()
        );

        detection.setDiseasedAreaPct(
                request.diseased_area_pct()
        );

        detection.setMlTreatment(
                request.treatment()
        );

        detection.setTreatmentPlan(
                request.treatmentPlan()
        );

        Detection saved =
                repository.save(
                        detection
                );

        return toResponse(saved);
    }

    public List<DetectionDtos.DetectionResponse>
    list(User user) {

        return repository
                .findAllByUserOrderByCreatedAtDesc(
                        user
                )
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public DetectionDtos.DetectionResponse
    get(
            User user,
            UUID id
    ) {

        Detection detection =
                repository
                        .findByIdAndUser(
                                id,
                                user
                        )
                        .orElseThrow(() ->
                                new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "Detection not found."
                                )
                        );

        return toResponse(
                detection
        );
    }

    public void delete(
            User user,
            UUID id
    ) {

        Detection detection =
                repository
                        .findByIdAndUser(
                                id,
                                user
                        )
                        .orElseThrow(() ->
                                new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "Detection not found."
                                )
                        );

        repository.delete(
                detection
        );
    }

    private DetectionDtos.DetectionResponse
    toResponse(
            Detection detection
    ) {

        return new DetectionDtos.DetectionResponse(
                detection.getId(),
                detection.getUser()
                        .getId()
                        .toString(),

                detection.getDisease(),

                detection.getSeverity(),

                detection.getDiseasedAreaPct(),

                detection.getMlTreatment(),

                detection.getTreatmentPlan(),

                detection.getCreatedAt()
        );
    }
}