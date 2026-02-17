package com.auth.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VerifyRequestDTO {

    @NotBlank(message = "please enter otp")
    private long otp;
}
