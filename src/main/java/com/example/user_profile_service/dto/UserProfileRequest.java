package com.example.user_profile_service.dto;
import com.example.user_profile_service.entity.UserProfile;
import jakarta.validation.constraints.*;

public record UserProfileRequest(
        @NotBlank String firstName,
        @NotBlank String lastName,
        @NotBlank @Email String email,
        String phone,
        @Size(max = 500) String bio
) {
    public UserProfile toEntity() {
        UserProfile profile = new UserProfile();
        profile.setFirstName(firstName);
        profile.setLastName(lastName);
        profile.setEmail(email);
        profile.setPhone(phone);
        profile.setBio(bio);
        return profile;
    }
}
