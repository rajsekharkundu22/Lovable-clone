package com.lovable.clone.com.service;

import com.lovable.clone.com.dto.member.InviteMemberRequest;
import com.lovable.clone.com.dto.member.ProjectMemberResponse;
import com.lovable.clone.com.dto.member.UpdateMemberRoleRequest;

import java.util.List;

public interface ProjectMemberService {
    List<ProjectMemberResponse> getAllMembers(Long userId, Long projectId);

    ProjectMemberResponse inviteMember(Long userId, Long projectId, InviteMemberRequest request);

    ProjectMemberResponse updateMemberRole(Long userId, Long projectId, Long memberId, UpdateMemberRoleRequest request);

    ProjectMemberResponse deleteProjectMember(Long userId, Long projectId, Long memberId);
}
