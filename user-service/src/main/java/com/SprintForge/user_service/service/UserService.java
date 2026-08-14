package com.SprintForge.user_service.service;

import java.util.List;

import com.SprintForge.user_service.dto.UpdateUserRequest;
import com.SprintForge.user_service.dto.UserProfileResponse;
import com.SprintForge.user_service.entity.UserProfile;

    public interface UserService {

        UserProfileResponse createUser(UserProfile userProfile);

        UserProfileResponse getUserById(Long id);

        UserProfileResponse getUserByAuthUserId(Long authUserId);

        List<UserProfileResponse> getAllUsers();

        UserProfileResponse updateUser(
                Long id,
                UpdateUserRequest request);

        void deleteUser(Long id);
    }
