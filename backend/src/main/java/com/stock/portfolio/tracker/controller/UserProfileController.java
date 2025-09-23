package com.stock.portfolio.tracker.controller;

import com.stock.portfolio.tracker.dto.UserResponseDto;
import com.stock.portfolio.tracker.entity.User;
import com.stock.portfolio.tracker.repo.UserRepository;
import com.stock.portfolio.tracker.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.nio.file.AccessDeniedException;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserProfileController {
    private final UserService userService;

    @GetMapping("/{id}")
//    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponseDto> getUser(
            @PathVariable Long id) throws AccessDeniedException {
        return ResponseEntity.ok(userService.getUser(id));
    }
}
