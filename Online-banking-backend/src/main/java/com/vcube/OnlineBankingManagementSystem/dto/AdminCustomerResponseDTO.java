package com.vcube.OnlineBankingManagementSystem.dto;

import java.time.LocalDateTime;

import com.vcube.OnlineBankingManagementSystem.entity.Role;

import lombok.Data;

@Data
public class AdminCustomerResponseDTO {

    private Long userId;

    private String fullName;

    private String email;

    private String phone;

    private Role role;

    private boolean enabled;

    private LocalDateTime createdAt;
}