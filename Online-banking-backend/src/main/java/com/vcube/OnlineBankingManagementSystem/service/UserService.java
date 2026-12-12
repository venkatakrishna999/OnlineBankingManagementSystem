package com.vcube.OnlineBankingManagementSystem.service;

import com.vcube.OnlineBankingManagementSystem.dto.LoginRequestDTO;
import com.vcube.OnlineBankingManagementSystem.dto.LoginResponseDTO;
import com.vcube.OnlineBankingManagementSystem.dto.UserRequestDTO;
import com.vcube.OnlineBankingManagementSystem.dto.UserResponseDTO;

public interface UserService {

    UserResponseDTO registerUser(UserRequestDTO request);
    LoginResponseDTO loginUser(LoginRequestDTO request);
    UserResponseDTO getUserProfile(String email);
}
