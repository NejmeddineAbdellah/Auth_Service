package com.schoole.securityservice.dto;

import com.schoole.securityservice.model.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    @NotBlank(message = "Full Name is required")
    private String fullName;

    @NotBlank(message = "Username is required")
    private String username;

    @Size(min = 4 , message = "password must be at least 4 characters")
    @NotBlank(message = "Password is required")
    private String password;

    private Role role;

}
