package com.taskboard.users.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserLoginRequestDto {

    @NotBlank(message = "Email is required field")
    @Email(message = "Please provide a valid email address.")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;
}
