
package com.SprintForge.user_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SprintForge.user_service.dto.UpdateUserRequest;
import com.SprintForge.user_service.dto.UserProfileResponse;
import com.SprintForge.user_service.entity.UserProfile;
import com.SprintForge.user_service.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserProfileResponse> createUser(
            @RequestBody UserProfile userProfile) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userService.createUser(userProfile));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserProfileResponse> getUserById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                userService.getUserById(id)
        );
    }

    @GetMapping("/auth/{authUserId}")
    public ResponseEntity<UserProfileResponse> getUserByAuthUserId(
            @PathVariable Long authUserId) {

        return ResponseEntity.ok(
                userService.getUserByAuthUserId(authUserId)
        );
    }
    
    @GetMapping
    public ResponseEntity<List<UserProfileResponse>> getAllUsers() {

        return ResponseEntity.ok(
                userService.getAllUsers()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserProfileResponse> updateUser(
            @PathVariable Long id,
            @RequestBody UpdateUserRequest request) {

        return ResponseEntity.ok(
                userService.updateUser(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(
            @PathVariable Long id) {

        userService.deleteUser(id);

        return ResponseEntity.ok(
                "User profile deleted successfully"
        );
    }
}