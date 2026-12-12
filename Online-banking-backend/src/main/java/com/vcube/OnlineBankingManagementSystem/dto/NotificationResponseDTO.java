package com.vcube.OnlineBankingManagementSystem.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class NotificationResponseDTO {

    private Long notificationId;

    private String title;

    private String message;

    private boolean readStatus;

    private LocalDateTime createdAt;
}