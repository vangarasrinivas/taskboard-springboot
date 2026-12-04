package com.taskboard.users.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public class UserLoginResponseDto {

    private String accessToken;
    private String refreshToken;
    private UserResponseDto user;

}