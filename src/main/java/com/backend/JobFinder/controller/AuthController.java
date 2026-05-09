package com.backend.JobFinder.controller;

import com.backend.JobFinder.common.ApiResponse;
import com.backend.JobFinder.dto.requestDto.LoginRequest;
import com.backend.JobFinder.dto.requestDto.RefreshTokenRequest;
import com.backend.JobFinder.dto.requestDto.RegisterRequest;
import com.backend.JobFinder.dto.requestDto.VarifyOtpRequest;
import com.backend.JobFinder.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ApiResponse<?> register(
            @RequestBody RegisterRequest request) {

        authService.register(request);

        return ApiResponse.success(
                "OTP sent"
        );
    }

    @PostMapping("/verify-otp")
    public ApiResponse<?> verifyOtp(
            @RequestBody VarifyOtpRequest request) {

        authService.verifyOtp(request);

        return ApiResponse.success(
                "Account verified"
        );
    }

    @PostMapping("/login")
    public ApiResponse<?> login(
            @RequestBody LoginRequest request) {

        return ApiResponse.success(
                authService.login(request)
        );
    }

    @PostMapping("/refresh")
    public ApiResponse<?> refresh(
            @RequestBody RefreshTokenRequest request) {

        return ApiResponse.success(
                authService.refreshToken(request)
        );
    }

    @PostMapping("/logout")
    public ApiResponse<?> logout(
            @RequestBody RefreshTokenRequest request) {

        authService.logout(
                request.getRefreshToken()
        );

        return ApiResponse.success(
                "Logged out"
        );
    }
}