
package com.taskboard.users.controller;

import com.taskboard.common.response.ApiResponse;
import com.taskboard.users.dto.UserLoginRequestDto;
import com.taskboard.users.dto.UserLoginResponseDto;
import com.taskboard.users.dto.UserRequestDto;
import com.taskboard.users.dto.UserResponseDto;
import com.taskboard.users.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponseDto>> registerUser(
            @Valid @RequestBody UserRequestDto userRequestDto) {

        UserResponseDto userResponseDto =
                userService.registerUser(userRequestDto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "User registered successfully.",
                        userResponseDto
                ));
    }



    @PostMapping("/login")
    public ResponseEntity<ApiResponse<UserLoginResponseDto>> loginUser(
            @Valid @RequestBody
            UserLoginRequestDto userLoginRequestDto){
        UserLoginResponseDto loginRes = userService.loginUser(userLoginRequestDto);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Login successful.",
                        loginRes
                )

        );


    }
}
