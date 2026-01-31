package com.goutam.project.Lovable_AI_Clone.dto.Project;

import jakarta.persistence.criteria.CriteriaBuilder;

import java.time.Instant;

public record ProjectSummaryResponse(

        Long id,
        String name,
        Instant createdAt,
        Instant updatedAt
) {
}
