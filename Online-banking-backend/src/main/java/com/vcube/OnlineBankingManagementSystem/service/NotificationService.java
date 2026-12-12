package com.vcube.OnlineBankingManagementSystem.service;

import java.util.List;

import com.vcube.OnlineBankingManagementSystem.dto.NotificationResponseDTO;

public interface NotificationService {

    List<NotificationResponseDTO> getMyNotifications(String email);

    List<NotificationResponseDTO> getUnreadNotifications(String email);

    NotificationResponseDTO markAsRead(Long notificationId, String email);

    void createNotification(Long userId, String title, String message);
}