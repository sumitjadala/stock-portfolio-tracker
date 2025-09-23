package com.stock.portfolio.tracker.controller;

import com.stock.portfolio.tracker.dto.LoginRequestDto;
import com.stock.portfolio.tracker.dto.LoginResponseDto;
import com.stock.portfolio.tracker.dto.UserRequestDto;
import com.stock.portfolio.tracker.dto.UserResponseDto;
import com.stock.portfolio.tracker.entity.User;
import com.stock.portfolio.tracker.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @Operation(summary = "Register a new user", description = "Accepts email, password and role")
    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> register(@RequestBody UserRequestDto dto) {
        UserResponseDto user = userService.registerUser(dto);
        return ResponseEntity.ok(user);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto request) {
        UserResponseDto user = userService.login(request.getEmail(), request.getPassword());
        User userEntity = userService.getUserEntityByEmail(request.getEmail());
        String token = userService.generateJwtForUser(userEntity);

        return ResponseEntity.ok(new LoginResponseDto(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole(),
                token
        ));
    }

}
