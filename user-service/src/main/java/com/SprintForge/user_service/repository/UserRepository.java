package com.SprintForge.user_service.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SprintForge.user_service.entity.UserProfile;

public interface UserRepository extends JpaRepository<UserProfile, Long> {

    Optional<UserProfile> findByAuthUserId(Long authUserId);

    boolean existsByAuthUserId(Long authUserId);
}