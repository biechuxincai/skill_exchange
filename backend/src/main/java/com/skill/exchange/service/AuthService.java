package com.skill.exchange.service;

import com.skill.exchange.dto.AuthResponse;
import com.skill.exchange.dto.LoginRequest;
import com.skill.exchange.dto.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}
