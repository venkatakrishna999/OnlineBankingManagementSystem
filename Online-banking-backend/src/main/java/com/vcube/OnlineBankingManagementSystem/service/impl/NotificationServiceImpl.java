package com.vcube.OnlineBankingManagementSystem.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vcube.OnlineBankingManagementSystem.dto.NotificationResponseDTO;
import com.vcube.OnlineBankingManagementSystem.entity.Notification;
import com.vcube.OnlineBankingManagementSystem.entity.User;
import com.vcube.OnlineBankingManagementSystem.repository.NotificationRepository;
import com.vcube.OnlineBankingManagementSystem.repository.UserRepository;
import com.vcube.OnlineBankingManagementSystem.service.NotificationService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponseDTO> getMyNotifications(String email) {

        User user = findUser(email);

        return notificationRepository
                .findByUserUserIdOrderByCreatedAtDesc(user.getUserId())
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponseDTO> getUnreadNotifications(String email) {

        User user = findUser(email);

        return notificationRepository
                .findByUserUserIdAndReadStatusFalseOrderByCreatedAtDesc(
                        user.getUserId())
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    @Transactional
    public NotificationResponseDTO markAsRead(
            Long notificationId, String email) {

        User user = findUser(email);

        Notification notification = notificationRepository
                .findById(notificationId)
                .orElseThrow(() ->
                        new RuntimeException("Notification not found"));

        if (!notification.getUser().getUserId()
                .equals(user.getUserId())) {
            throw new RuntimeException(
                    "You cannot access this notification");
        }

        notification.setReadStatus(true);

        return mapToDTO(notificationRepository.save(notification));
    }

    @Override
    @Transactional
    public void createNotification(
            Long userId, String title, String message) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Notification notification = new Notification();

        notification.setTitle(title);
        notification.setMessage(message);
        notification.setReadStatus(false);
        notification.setCreatedAt(LocalDateTime.now());
        notification.setUser(user);

        notificationRepository.save(notification);
    }

    private User findUser(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }

    private NotificationResponseDTO mapToDTO(
            Notification notification) {

        NotificationResponseDTO response =
                new NotificationResponseDTO();

        response.setNotificationId(
                notification.getNotificationId());

        response.setTitle(notification.getTitle());

        response.setMessage(notification.getMessage());

        response.setReadStatus(notification.isReadStatus());

        response.setCreatedAt(notification.getCreatedAt());

        return response;
    }
}