package com.schoole.securityservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
public class TokenPair {
    private String accessToken;
    private String refreshToken;
}
