package com.SprintForge.user_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.SprintForge.user_service.dto.UpdateUserRequest;
import com.SprintForge.user_service.dto.UserProfileResponse;
import com.SprintForge.user_service.entity.UserProfile;
import com.SprintForge.user_service.exception.UserNotFoundException;
import com.SprintForge.user_service.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserProfileResponse createUser(UserProfile userProfile) {

        UserProfile savedUser = userRepository.save(userProfile);

        return mapToResponse(savedUser);
    }

    @Override
    public UserProfileResponse getUserById(Long id) {

        UserProfile user = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User profile not found with id: " + id
                        ));

        return mapToResponse(user);
    }

    @Override
    public UserProfileResponse getUserByAuthUserId(Long authUserId) {

        UserProfile user = userRepository
                .findByAuthUserId(authUserId)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User profile not found with authUserId: "
                                        + authUserId
                        ));

        return mapToResponse(user);
    }
    
    @Override
    public List<UserProfileResponse> getAllUsers() {

        return userRepository
                .findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    

    @Override
    public UserProfileResponse updateUser(
            Long id,
            UpdateUserRequest request) {

        UserProfile user = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User profile not found with id: " + id
                        ));

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPhone(request.getPhone());

        UserProfile updatedUser = userRepository.save(user);

        return mapToResponse(updatedUser);
    }

    @Override
    public void deleteUser(Long id) {

        UserProfile user = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User profile not found with id: " + id
                        ));

        userRepository.delete(user);
    }

    private UserProfileResponse mapToResponse(UserProfile user) {

        return new UserProfileResponse(
                user.getId(),
                user.getAuthUserId(),
                user.getUsername(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getPhone()
        );
    }
}