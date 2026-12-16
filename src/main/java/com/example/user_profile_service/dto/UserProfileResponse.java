package com.example.user_profile_service.dto;

import com.example.user_profile_service.entity.UserProfile;
import java.time.LocalDateTime;

public record UserProfileResponse(
        Long id, String firstName, String lastName, String email,
        String phone, String bio,
        LocalDateTime createdAt, LocalDateTime updatedAt
) {
    public static UserProfileResponse from(UserProfile p) {
        return new UserProfileResponse(p.getId(), p.getFirstName(), p.getLastName(),
                p.getEmail(), p.getPhone(), p.getBio(),
                p.getCreatedAt(), p.getUpdatedAt());
    }
}


