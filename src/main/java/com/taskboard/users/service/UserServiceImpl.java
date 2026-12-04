package com.taskboard.users.service;

import com.taskboard.common.exception.InvalidCredentialsException;
import com.taskboard.config.JwtService;
import com.taskboard.users.dto.UserLoginRequestDto;
import com.taskboard.users.dto.UserLoginResponseDto;
import com.taskboard.users.dto.UserRequestDto;
import com.taskboard.users.dto.UserResponseDto;
import com.taskboard.users.entity.UserEntity;
import com.taskboard.users.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;

    }

    @Override
    public UserResponseDto registerUser(UserRequestDto userRequestDto) {
        // Check whether email already exists
        if (userRepository.existsByEmail(userRequestDto.getEmail())) {
            throw new IllegalArgumentException("Email is already registered.");
        }

        //create user entity
        UserEntity userEntity = new UserEntity();
        userEntity.setEmail(userRequestDto.getEmail());
        userEntity.setName(userRequestDto.getName());

        // Encrypt password before saving
        userEntity.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));

        // Save user in database
        UserEntity saveduser = userRepository.save(userEntity);

        // Return response DTO (never expose password)
        UserResponseDto userResponse = new UserResponseDto();
        userResponse.setId(saveduser.getId());
        userResponse.setName(saveduser.getName());
        userResponse.setEmail(saveduser.getEmail());
        userResponse.setCreatedAt(saveduser.getCreatedAt());

        return userResponse;
    }


    @Override
    public UserLoginResponseDto loginUser(UserLoginRequestDto userLoginRequestDto) {

        // Find user by email
        UserEntity userEntity = userRepository
                .findByEmail(userLoginRequestDto.getEmail())
                .orElseThrow(() ->
                        new InvalidCredentialsException("Invalid email or password.")
                );

        // Verify password
        boolean passwordMatches = passwordEncoder.matches(
                userLoginRequestDto.getPassword(),
                userEntity.getPassword()
        );

        if (!passwordMatches) {
            throw new InvalidCredentialsException("Invalid email or password.");
        }

        // Generate JWT tokens
        String accessToken = jwtService.generateAccessToken(
                userEntity.getId(),
                userEntity.getEmail()
        );

        String refreshToken = jwtService.generateRefreshToken(
                userEntity.getId(),
                userEntity.getEmail()
        );

        // Prepare user details
        UserResponseDto userResponseDto = new UserResponseDto(
                userEntity.getId(),
                userEntity.getName(),
                userEntity.getEmail(),
                userEntity.getCreatedAt()
        );

        // Return login response
        return new UserLoginResponseDto(
                accessToken,
                refreshToken,
                userResponseDto
        );
    }
}


