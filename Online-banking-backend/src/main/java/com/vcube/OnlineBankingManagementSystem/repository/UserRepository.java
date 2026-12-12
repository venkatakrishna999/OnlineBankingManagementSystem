package com.vcube.OnlineBankingManagementSystem.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.OnlineBankingManagementSystem.entity.Role;
import com.vcube.OnlineBankingManagementSystem.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByPhone(String phone);
    

    List<User> findByRoleOrderByCreatedAtDesc(Role role);

    long countByRole(Role role);

}