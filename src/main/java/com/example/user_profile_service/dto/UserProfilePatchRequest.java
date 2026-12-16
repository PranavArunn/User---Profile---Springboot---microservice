package com.example.user_profile_service.dto;

import jakarta.validation.constraints.*;

public record UserProfilePatchRequest(
        @Pattern(regexp = ".*\\S.*", message = "must not be blank") String firstName,
        @Pattern(regexp = ".*\\S.*", message = "must not be blank") String lastName,
        @Email @Pattern(regexp = ".*\\S.*", message = "must not be blank") String email,
        String phone,
        @Size(max = 500) String bio
) {}
