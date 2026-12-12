package com.vcube.OnlineBankingManagementSystem.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.vcube.OnlineBankingManagementSystem.dto.UserResponseDTO;
import com.vcube.OnlineBankingManagementSystem.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserProfileController {

    private final UserService userService;

    @GetMapping("/profile")
    public ResponseEntity<UserResponseDTO> getProfile(
            Authentication authentication) {

        String email = authentication.getName();

        UserResponseDTO response =
                userService.getUserProfile(email);

        return ResponseEntity.ok(response);
    }
}