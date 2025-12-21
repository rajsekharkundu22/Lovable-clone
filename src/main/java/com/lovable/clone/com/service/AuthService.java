package com.lovable.clone.com.service;

import com.lovable.clone.com.dto.auth.AuthResponse;
import com.lovable.clone.com.dto.auth.LoginRequest;
import com.lovable.clone.com.dto.auth.SignupRequest;
import org.springframework.stereotype.Service;

@Service
public interface AuthService {
    AuthResponse signUp(SignupRequest request);

    AuthResponse login(LoginRequest request);
}
