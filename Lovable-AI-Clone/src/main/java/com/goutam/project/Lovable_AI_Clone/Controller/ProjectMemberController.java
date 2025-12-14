package com.goutam.project.Lovable_AI_Clone.Controller;

import com.goutam.project.Lovable_AI_Clone.Service.ProjectMemberService;
import com.goutam.project.Lovable_AI_Clone.Service.ProjectService;
import com.goutam.project.Lovable_AI_Clone.dto.Member.InviteMemberRequest;
import com.goutam.project.Lovable_AI_Clone.dto.Member.MemberResponse;
import com.goutam.project.Lovable_AI_Clone.dto.Member.UpdateMemberRoleRequest;
import com.goutam.project.Lovable_AI_Clone.entity.ProjectMember;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/project/{projectId}members")
@RequiredArgsConstructor

public class ProjectMemberController {
    private  final ProjectMemberService projectMemberService;

    @GetMapping
    public ResponseEntity<List<MemberResponse>> getProjectMembers(@PathVariable Long projectId) {
        Long userId = 1L;
        return ResponseEntity.ok(projectMemberService.getProjectMembers(projectId, userId));
    }
    @PostMapping
    public ResponseEntity<MemberResponse> inviteMember(@PathVariable Long projectId ,
                                                       @RequestBody InviteMemberRequest request){
        Long userId = 1L;
        return ResponseEntity.status(HttpStatus.CREATED).
                body(projectMemberService.inviteMember(projectId, request, userId));
    }

    @PatchMapping("/{memberId}")
    public ResponseEntity<MemberResponse> updateMemberRole(
            @PathVariable Long projectId,
            @PathVariable Long memberId,
            @RequestBody UpdateMemberRoleRequest request
    ) {
        Long userId = 1L;
        return ResponseEntity.ok(projectMemberService.updateMemberRole(projectId, memberId, request, userId));
    }

    @DeleteMapping("/{memberId}")
    public ResponseEntity<MemberResponse> deleteMember(
            @PathVariable Long projectId,
            @PathVariable Long memberId
    ) {
        Long userId = 1L;
        return ResponseEntity.ok(projectMemberService.deleteProjectMember(projectId, memberId, userId));
    }

}
