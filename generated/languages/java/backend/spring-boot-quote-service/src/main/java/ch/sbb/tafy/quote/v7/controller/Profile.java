package ch.sbb.tafy.quote.v7.controller;

import ch.sbb.tafy.quote.v7.service.ProfileDTO;
import ch.sbb.tafy.quote.v7.service.ProfileService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("profileV7")
@RequestMapping("/v7/profile")
@Slf4j
public class Profile {

    private final ProfileService profileService;

    public Profile(ProfileService profileService) {
        this.profileService = profileService;
    }

    /**
     * Get all user profiles
     */
    @GetMapping
    public ResponseEntity<List<ProfileDTO>> getAllProfiles() {
        log.info("Get all profiles");

        return ResponseEntity.ok(profileService.getAllProfiles());
    }

    /**
     * Get a user profile by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProfileDTO> getProfileById(@PathVariable Long id) {
        log.info("Get profile by ID: {}", id);

        return profileService.getProfileById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Get a user profile by email
     */
    @GetMapping("/email/{email}")
    public ResponseEntity<ProfileDTO> getProfileByEmail(@PathVariable String email) {
        log.info("Get profile by email: {}", email);

        return profileService.getProfileByEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Create a new user profile
     */
    @PostMapping
    public ResponseEntity<ProfileDTO> createProfile(@RequestBody ProfileDTO request) {
        try {
            ProfileDTO createdProfile = profileService.createProfile(request.getEmail());
            return ResponseEntity.status(HttpStatus.CREATED).body(createdProfile);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Update an existing user profile
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProfileDTO> updateProfile(@PathVariable Long id, @RequestBody ProfileDTO request) {
        try {
            ProfileDTO updatedProfile = profileService.updateProfile(id, request.getEmail());
            return ResponseEntity.ok(updatedProfile);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (java.util.NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Delete a user profile by ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProfile(@PathVariable Long id) {
        try {
            profileService.deleteProfile(id);
            return ResponseEntity.noContent().build();
        } catch (java.util.NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Delete a user profile by email
     */
    @DeleteMapping("/email/{email}")
    public ResponseEntity<Void> deleteProfileByEmail(@PathVariable String email) {
        try {
            profileService.deleteProfileByEmail(email);
            return ResponseEntity.noContent().build();
        } catch (java.util.NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

