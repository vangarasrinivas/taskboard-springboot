package com.taskboard.users.service;

import com.taskboard.users.dto.UserLoginRequestDto;
import com.taskboard.users.dto.UserLoginResponseDto;
import com.taskboard.users.dto.UserRequestDto;
import com.taskboard.users.dto.UserResponseDto;

public interface UserService {
    UserResponseDto registerUser(UserRequestDto userRequestDto);

    UserLoginResponseDto loginUser(UserLoginRequestDto userLoginRequestDto);
}
