package com.SprintForge.auth_service.service;


import com.SprintForge.auth_service.dto.AuthResponse;
import com.SprintForge.auth_service.dto.LoginRequest;
import com.SprintForge.auth_service.dto.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}
