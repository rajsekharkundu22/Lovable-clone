package com.lovable.clone.com.dto.project;

import com.lovable.clone.com.dto.auth.UserProfileResponse;

import java.time.Instant;

public record ProjectResponse(Long id, String name, UserProfileResponse owner, Instant createdAt, Instant updatedAt) {
}
