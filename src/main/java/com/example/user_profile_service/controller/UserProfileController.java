package com.example.user_profile_service.controller;

import com.example.user_profile_service.dto.UserProfilePatchRequest;
import com.example.user_profile_service.entity.UserProfile;
import com.example.user_profile_service.service.UserProfileService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.example.user_profile_service.dto.UserProfileRequest;
import com.example.user_profile_service.dto.UserProfileResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/profiles")
public class UserProfileController {

    private final UserProfileService service;

    public UserProfileController(UserProfileService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserProfileResponse create(@Valid @RequestBody UserProfileRequest request) {
        return UserProfileResponse.from(service.create(request.toEntity()));
    }

    @GetMapping("/{id}")
    public UserProfileResponse getById(@PathVariable Long id) {
        return UserProfileResponse.from(service.getById(id));
    }

    @GetMapping
    public PagedModel<UserProfileResponse> getAll(Pageable pageable) {
        return new PagedModel<>(service.getAll(pageable).map(UserProfileResponse::from));
    }

    @PutMapping("/{id}")
    public UserProfileResponse update(@PathVariable Long id,
                                      @Valid @RequestBody UserProfileRequest request) {
        return UserProfileResponse.from(service.update(id, request.toEntity()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }


    @PatchMapping("/{id}")
    public UserProfileResponse patch(@PathVariable Long id,
                                     @Valid @RequestBody UserProfilePatchRequest request) {
        return UserProfileResponse.from(service.patch(id, request));
    }



}
