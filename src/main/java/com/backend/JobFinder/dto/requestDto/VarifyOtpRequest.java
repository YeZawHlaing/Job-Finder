package com.backend.JobFinder.dto.requestDto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VarifyOtpRequest {

    private String email;

    private String otp;
}
