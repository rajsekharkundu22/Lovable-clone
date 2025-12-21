package com.lovable.clone.com.controller;

import com.lovable.clone.com.dto.member.InviteMemberRequest;
import com.lovable.clone.com.dto.member.ProjectMemberResponse;
import com.lovable.clone.com.dto.member.UpdateMemberRoleRequest;
import com.lovable.clone.com.service.ProjectMemberService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/projects/{id}/members")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ProjectMemberController {

    ProjectMemberService projectMemberService;

    @GetMapping
    public ResponseEntity<List<ProjectMemberResponse>> getAllMembers(@PathVariable Long projectId) {
        Long userId = 1L;
        return ResponseEntity.ok(projectMemberService.getAllMembers(userId, projectId));
    }

    @PostMapping
    public ResponseEntity<ProjectMemberResponse> inviteMember(@PathVariable Long projectId, @RequestBody InviteMemberRequest request) {
        Long userId = 1L;
        return ResponseEntity.status(HttpStatus.CREATED).body(projectMemberService.inviteMember(userId, projectId, request));
    }

    @PatchMapping("/{memberId}")
    public ResponseEntity<ProjectMemberResponse> updateMemberRole(@PathVariable Long projectId, @PathVariable Long memberId, @RequestBody UpdateMemberRoleRequest request) {
        Long userId = 1L;
        return ResponseEntity.ok(projectMemberService.updateMemberRole(userId, projectId, memberId, request));
    }

    @DeleteMapping("/{memberId}")
    public ResponseEntity<ProjectMemberResponse> deleteMember(@PathVariable Long projectId, @PathVariable Long memberId) {
        Long userId = 1L;
        return ResponseEntity.ok(projectMemberService.deleteProjectMember(userId, projectId, memberId));
    }
}
