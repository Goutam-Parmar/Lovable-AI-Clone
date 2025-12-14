package com.goutam.project.Lovable_AI_Clone.dto.Project;

import com.goutam.project.Lovable_AI_Clone.dto.auth.UserProfileResponse;

import java.time.Instant;

public record ProjectResponse(
        Long id,
        String name,
        Instant createdAt,
        Instant updatedAt,
        UserProfileResponse owner

) {
}
