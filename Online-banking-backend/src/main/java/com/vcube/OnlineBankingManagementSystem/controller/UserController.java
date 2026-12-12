package com.vcube.OnlineBankingManagementSystem.controller;



import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.vcube.OnlineBankingManagementSystem.dto.LoginRequestDTO;
import com.vcube.OnlineBankingManagementSystem.dto.LoginResponseDTO;
import com.vcube.OnlineBankingManagementSystem.dto.UserRequestDTO;
import com.vcube.OnlineBankingManagementSystem.dto.UserResponseDTO;
import com.vcube.OnlineBankingManagementSystem.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> registerUser(
            @Valid @RequestBody UserRequestDTO request) {

        UserResponseDTO response = userService.registerUser(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @Valid @RequestBody LoginRequestDTO request) {

        return ResponseEntity.ok(userService.loginUser(request));
    }
}

