package com.goutam.project.Lovable_AI_Clone.dto.Member;

import com.goutam.project.Lovable_AI_Clone.enums.ProjectRole;

import java.time.Instant;

public record MemberResponse(
        Long userId ,
        String email,
        String name,
        String avatarUrl,
        ProjectRole role,
        Instant invitedAt
) {
}
