package com.backend.JobFinder.service;

public interface OtpService {
    public void sendOtp(String email);
    public void verifyOtp(String email, String otp);
}
