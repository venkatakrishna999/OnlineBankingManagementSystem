package com.vcube.OnlineBankingManagementSystem.dto;



import com.vcube.OnlineBankingManagementSystem.entity.Role;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponseDTO {

    private Long userId;

    private String fullName;

    private String email;

    private Role role;

    private String token;
}
