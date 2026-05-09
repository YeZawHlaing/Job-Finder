package com.backend.JobFinder.service.serviceImpl;

import com.backend.JobFinder.service.EmailService;
import com.backend.JobFinder.service.OtpService;
import com.backend.JobFinder.service.RedisService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class OtpServiceImpl
        implements OtpService {

    private final RedisService redisService;
    private final EmailService emailService;

    @Override
    public void sendOtp(String email) {

        String otp = String.valueOf(
                ThreadLocalRandom.current()
                        .nextInt(100000, 999999)
        );

        redisService.save(
                "otp:" + email,
                otp,
                300000
        );

        emailService.sendEmail(
                email,
                "OTP Verification",
                "Your OTP is: " + otp
        );
    }

    @Override
    public void verifyOtp(
            String email,
            String otp) {

        String storedOtp =
                (String) redisService.get("otp:" + email);

        if (storedOtp == null ||
                !storedOtp.equals(otp)) {

            throw new RuntimeException("Invalid OTP");
        }

        redisService.delete("otp:" + email);
    }
}