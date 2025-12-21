package com.lovable.clone.com.service;

import com.lovable.clone.com.dto.auth.UserProfileResponse;

public interface UserService {
    UserProfileResponse getProfile(Long userId);
}
