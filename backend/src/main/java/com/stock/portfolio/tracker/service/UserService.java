package com.stock.portfolio.tracker.service;

import com.stock.portfolio.tracker.dto.UserRequestDto;
import com.stock.portfolio.tracker.dto.UserResponseDto;
import com.stock.portfolio.tracker.entity.User;

public interface UserService {
    UserResponseDto registerUser(UserRequestDto dto);
    UserResponseDto getUser(Long id);

    UserResponseDto login(String email, String password);
    String generateJwtForUser(User user);

    User getUserEntityByEmail(String email);

    UserResponseDto getUserByEmail(String email);
}