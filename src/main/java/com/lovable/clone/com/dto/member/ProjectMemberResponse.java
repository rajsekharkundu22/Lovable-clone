package com.lovable.clone.com.dto.member;

import com.lovable.clone.com.enums.ProjectRole;

import java.time.Instant;

public record ProjectMemberResponse(Long userId, String name, String email, String avatarUrl, ProjectRole role, Instant invitedAt) {
}
