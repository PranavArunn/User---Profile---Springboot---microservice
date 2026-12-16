package com.example.user_profile_service.service;
import com.example.user_profile_service.dto.UserProfilePatchRequest;
import com.example.user_profile_service.entity.UserProfile;
import com.example.user_profile_service.repository.UserProfileRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserProfileService {

    private final UserProfileRepository repository;

    public UserProfileService(UserProfileRepository repository) {
        this.repository = repository;
    }

    public UserProfile create(UserProfile profile) {
        if (repository.existsByEmail(profile.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already in use");
        }
        return repository.save(profile);
    }

    public UserProfile getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Profile not found"));
    }

    public Page<UserProfile> getAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public UserProfile update(Long id, UserProfile changes) {
        UserProfile existing = getById(id);

        if (!existing.getEmail().equals(changes.getEmail())
                && repository.existsByEmail(changes.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already in use");
        }

        existing.setFirstName(changes.getFirstName());
        existing.setLastName(changes.getLastName());
        existing.setEmail(changes.getEmail());
        existing.setPhone(changes.getPhone());
        existing.setBio(changes.getBio());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.delete(getById(id));
    }


    public UserProfile patch(Long id, UserProfilePatchRequest changes) {
        UserProfile existing = getById(id);

        if (changes.email() != null
                && !changes.email().equals(existing.getEmail())
                && repository.existsByEmail(changes.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already in use");
        }

        if (changes.firstName() != null) existing.setFirstName(changes.firstName());
        if (changes.lastName() != null) existing.setLastName(changes.lastName());
        if (changes.email() != null) existing.setEmail(changes.email());
        if (changes.phone() != null) existing.setPhone(changes.phone());
        if (changes.bio() != null) existing.setBio(changes.bio());
        return repository.save(existing);
    }
}
