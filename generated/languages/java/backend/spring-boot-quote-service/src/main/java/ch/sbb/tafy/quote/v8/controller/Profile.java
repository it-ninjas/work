package ch.sbb.tafy.quote.v8.controller;

import ch.sbb.tafy.quote.v8.service.ProfileDTO;
import ch.sbb.tafy.quote.v8.service.ProfileService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController("profileV8")
@RequestMapping("/v8/profile")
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
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<ProfileDTO>> getAllProfiles() {
        log.info("Get all profiles");
        return ResponseEntity.ok(profileService.getAllProfiles());
    }

    /**
     * Get a user profile by ID
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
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
    @PreAuthorize("hasRole('ROLE_ADMIN')")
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
    public ResponseEntity<ProfileDTO> createProfile(@RequestBody ProfileDTO profile, Principal principal) {
        String userName = principal.getName();

        ProfileDTO createdProfile = profileService.createProfile(profile, userName);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProfile);
    }

    /**
     * Update an existing user profile
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<ProfileDTO> updateProfile(@PathVariable Long id, @RequestBody ProfileDTO request) {
        ProfileDTO updatedProfile = profileService.updateProfile(id, request.getEmail());
        return ResponseEntity.ok(updatedProfile);
    }

    /**
     * Delete a user profile by ID
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteProfile(@PathVariable Long id) {
        profileService.deleteProfile(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Delete a user profile by email
     */
    @DeleteMapping("/email/{email}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteProfileByEmail(@PathVariable String email) {
        profileService.deleteProfileByEmail(email);
        return ResponseEntity.noContent().build();
    }
}

