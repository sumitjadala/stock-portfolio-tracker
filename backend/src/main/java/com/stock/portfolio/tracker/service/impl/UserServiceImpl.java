package com.stock.portfolio.tracker.service.impl;

import com.stock.portfolio.tracker.dto.UserRequestDto;
import com.stock.portfolio.tracker.dto.UserResponseDto;
import com.stock.portfolio.tracker.entity.User;
import com.stock.portfolio.tracker.repo.UserRepository;
import com.stock.portfolio.tracker.service.UserService;
import com.stock.portfolio.tracker.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    @Override
    public UserResponseDto registerUser(UserRequestDto dto) {
        if (userRepo.findByEmail(dto.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already registered");
        }
        User user = User.builder()
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .role("USER")
                .mobileNumber(dto.getMobileNumber())
                .fullName(dto.getFullName())
                .enabled(true)
                .build();
        user = userRepo.save(user);
        return toDto(user);
    }

    @Override
    public UserResponseDto getUser(Long id) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return toDto(user);
    }

    @Override
    public UserResponseDto login(String email, String password) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));
        if (!passwordEncoder.matches(password, user.getPassword()))
            throw new IllegalArgumentException("Invalid credentials");
        return toDto(user);
    }

    @Override
    public String generateJwtForUser(User user) {
        return jwtUtil.generateToken(
                user.getEmail(),
                Map.of("role", user.getRole(), "userId", user.getUuid())
        );
    }

    @Override
    public User getUserEntityByEmail(String email) {
        return userRepo.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }

    @Override
    public UserResponseDto getUserByEmail(String email) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Invalid Email Id"));
        return toDto(user);
    }

    private UserResponseDto toDto(User user) {
        return UserResponseDto.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .mobileNumber(user.getMobileNumber())
                .role(user.getRole())
                .enabled(user.isEnabled())
                .build();
    }
}