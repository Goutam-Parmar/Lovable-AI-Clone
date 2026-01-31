package com.goutam.project.Lovable_AI_Clone.Service;

import com.goutam.project.Lovable_AI_Clone.dto.Member.InviteMemberRequest;
import com.goutam.project.Lovable_AI_Clone.dto.Member.MemberResponse;
import com.goutam.project.Lovable_AI_Clone.dto.Member.UpdateMemberRoleRequest;
import com.goutam.project.Lovable_AI_Clone.entity.ProjectMember;

import java.util.List;

public interface ProjectMemberService {
    List<MemberResponse> getProjectMembers(Long projectId, Long userId);

    MemberResponse inviteMember(Long projectId, InviteMemberRequest request, Long userId);


    MemberResponse updateMemberRole(Long projectId, Long memberId, UpdateMemberRoleRequest request, Long userId);

    MemberResponse deleteProjectMember(Long projectId, Long memberId, Long userId);
}
