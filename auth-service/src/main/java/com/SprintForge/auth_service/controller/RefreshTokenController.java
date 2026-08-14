package com.SprintForge.auth_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.SprintForge.auth_service.dto.RefreshTokenRequest;
import com.SprintForge.auth_service.entity.RefreshToken;
import com.SprintForge.auth_service.entity.User;
import com.SprintForge.auth_service.security.JwtService;
import com.SprintForge.auth_service.service.RefreshTokenService;

@RestController
@RequestMapping("/api/auth")
public class RefreshTokenController {

    private final RefreshTokenService refreshTokenService;
    private final JwtService jwtService;

    public RefreshTokenController(
            RefreshTokenService refreshTokenService,
            JwtService jwtService) {

        this.refreshTokenService = refreshTokenService;
        this.jwtService = jwtService;
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refreshToken(
            @RequestBody RefreshTokenRequest request) {

        // Find refresh token
        RefreshToken refreshToken =
                refreshTokenService.findByToken(
                        request.getRefreshToken()
                );

        // Check expiration
        refreshTokenService.verifyExpiration(
                refreshToken
        );

        // Get user
        User user = refreshToken.getUser();

        // Generate new access token
        String accessToken =
                jwtService.generateToken(
                        user.getId(),
                        user.getUsername(),
                        user.getRole()
                );

        return ResponseEntity.ok(
                new RefreshResponse(
                        accessToken,
                        "Bearer"
                )
        );
    }

    public static class RefreshResponse {

        private String accessToken;
        private String tokenType;

        public RefreshResponse(
                String accessToken,
                String tokenType) {

            this.accessToken = accessToken;
            this.tokenType = tokenType;
        }

        public String getAccessToken() {
            return accessToken;
        }

        public String getTokenType() {
            return tokenType;
        }
    }
}