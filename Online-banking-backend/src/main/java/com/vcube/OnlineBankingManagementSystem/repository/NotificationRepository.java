package com.vcube.OnlineBankingManagementSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.OnlineBankingManagementSystem.entity.Notification;

public interface NotificationRepository
        extends JpaRepository<Notification, Long> {

    List<Notification> findByUserUserIdOrderByCreatedAtDesc(
            Long userId);

    List<Notification> findByUserUserIdAndReadStatusFalseOrderByCreatedAtDesc(
            Long userId);
}