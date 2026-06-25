package com.backend.JobFinder.service.serviceImpl;

import com.backend.JobFinder.common.enumTypes.Role;
import com.backend.JobFinder.dto.requestDto.LoginRequest;
import com.backend.JobFinder.dto.requestDto.RefreshTokenRequest;
import com.backend.JobFinder.dto.requestDto.RegisterRequest;
import com.backend.JobFinder.dto.requestDto.VarifyOtpRequest;
import com.backend.JobFinder.dto.responseDto.AuthResponse;
import com.backend.JobFinder.entity.User;
import com.backend.JobFinder.repository.UserRepository;
import com.backend.JobFinder.security.JwtService;
import com.backend.JobFinder.service.AuthService;
import com.backend.JobFinder.service.OtpService;
import com.backend.JobFinder.service.RedisService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RedisService redisService;
    private final OtpService otpService;

    @Override
    public void register(RegisterRequest request) {

        if (userRepository.existsByEmail(
                request.getEmail())) {

            throw new RuntimeException(
                    "Email already exists"
            );
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                )
                .role(Role.ROLE_SEEKER)
                .enabled(false)
                .build();

        userRepository.save(user);

        otpService.sendOtp(request.getEmail());
    }
//@Override
//public void register(RegisterRequest request) {
//
//    if (request.getRole() == Role.ROLE_ADMIN) {
//
//        throw new RuntimeException(
//                "Invalid role"
//        );
//    }
//
//    User user = User.builder()
//            .name(request.getName())
//            .email(request.getEmail())
//            .password(
//                    passwordEncoder.encode(
//                            request.getPassword()
//                    )
//            )
//            .role(request.getRole())
//            .enabled(false)
//            .build();
//
//    userRepository.save(user);
//
//    otpService.sendOtp(user.getEmail());
//}

    @Override
    public void verifyOtp(
            VarifyOtpRequest request) {

        otpService.verifyOtp(
                request.getEmail(),
                request.getOtp()
        );

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow();

        user.setEnabled(true);

        userRepository.save(user);
    }

    @Override
    public AuthResponse login(
            LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow();

        String accessToken =
                jwtService.generateAccessToken(user);

        String refreshToken =
                jwtService.generateRefreshToken(user);

        redisService.save(
                "refresh:" + user.getEmail(),
                refreshToken,
                604800000
        );

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    @Override
    public AuthResponse refreshToken(
            RefreshTokenRequest request) {

        String email =
                jwtService.extractEmail(
                        request.getRefreshToken()
                );

        String savedToken =
                (String) redisService.get(
                        "refresh:" + email
                );

        if (savedToken == null ||
                !savedToken.equals(
                        request.getRefreshToken())) {

            throw new RuntimeException(
                    "Invalid refresh token"
            );
        }

        User user = userRepository
                .findByEmail(email)
                .orElseThrow();

        String newAccessToken =
                jwtService.generateAccessToken(user);

        return AuthResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(savedToken)
                .build();
    }

    @Override
    public void logout(String refreshToken) {

        String email =
                jwtService.extractEmail(refreshToken);

        redisService.delete("refresh:" + email);
    }
}