package com.goutam.project.Lovable_AI_Clone.dto.Member;

import com.goutam.project.Lovable_AI_Clone.enums.ProjectRole;

public record InviteMemberRequest(
        String email,
        ProjectRole role
) {
}
