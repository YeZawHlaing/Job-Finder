package com.backend.JobFinder.service;

import com.backend.JobFinder.dto.requestDto.LoginRequest;
import com.backend.JobFinder.dto.requestDto.RefreshTokenRequest;
import com.backend.JobFinder.dto.requestDto.RegisterRequest;
import com.backend.JobFinder.dto.requestDto.VarifyOtpRequest;
import com.backend.JobFinder.dto.responseDto.AuthResponse;

public interface AuthService {

    void register(RegisterRequest request);

    void verifyOtp(VarifyOtpRequest request);

    AuthResponse login(LoginRequest request);

    AuthResponse refreshToken(
            RefreshTokenRequest request);

    void logout(String refreshToken);
}