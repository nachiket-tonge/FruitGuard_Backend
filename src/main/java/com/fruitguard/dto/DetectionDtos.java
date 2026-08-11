package com.fruitguard.dto;

import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public final class DetectionDtos {

    private DetectionDtos() {}

    public record CreateDetectionRequest(

            @NotBlank
            String result,

            @NotBlank
            String severity,

            BigDecimal diseased_area_pct,

            String treatment,

            String treatmentPlan
    ) {}

    public record DetectionResponse(

            UUID id,

            String userId,

            String result,

            String severity,

            BigDecimal diseased_area_pct,

            String treatment,

            String treatmentPlan,

            LocalDateTime created_at
    ) {}
}