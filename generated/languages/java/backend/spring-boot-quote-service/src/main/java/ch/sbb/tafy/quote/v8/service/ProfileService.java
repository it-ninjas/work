package ch.sbb.tafy.quote.v8.service;

import ch.sbb.tafy.quote.v8.persistence.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service("profileServiceV8")
public class ProfileService {
    private final ProfileRepository repository;
    private final UserRepository userRepository;

    public ProfileService(ProfileRepository repository, UserRepository userRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
    }

    /**
     * Create a new user profile
     */
    public ProfileDTO createProfile(ProfileDTO profile, String userName) {
        if (repository.findByEmail(profile.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already exists: " + profile.getEmail());
        }

        UserEntity user = userRepository.findByUsername(userName)
                .orElseThrow(() -> new NoSuchElementException("User not found with username: " + userName));

        ProfileEntity entity = new ProfileEntity(profile.getEmail(), user);
        return toDTO(repository.save(entity));
    }

    /**
     * Get all user profiles
     */
    public List<ProfileDTO> getAllProfiles() {
        return repository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    /**
     * Get a user profile by ID
     */
    public Optional<ProfileDTO> getProfileById(Long id) {
        return repository.findById(id).map(this::toDTO);
    }

    /**
     * Get a user profile by email
     */
    public Optional<ProfileDTO> getProfileByEmail(String email) {
        return repository.findByEmail(email).map(this::toDTO);
    }

    /**
     * Update a user profile
     */
    public ProfileDTO updateProfile(Long id, String email) {
        ProfileEntity entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Profile not found with id: " + id));

        // Check if new email is already taken by another profile
        if (!entity.getEmail().equals(email) && repository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Email already exists: " + email);
        }

        entity.setEmail(email);
        return toDTO(repository.save(entity));
    }

    /**
     * Delete a user profile by ID
     */
    public void deleteProfile(Long id) {
        ProfileEntity entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Profile not found with id: " + id));
        repository.delete(entity);
    }

    /**
     * Delete a user profile by email
     */
    public void deleteProfileByEmail(String email) {
        ProfileEntity entity = repository.findByEmail(email)
                .orElseThrow(() -> new NoSuchElementException("Profile not found with email: " + email));
        repository.delete(entity);
    }

    /**
     * Check if a profile exists by email
     */
    public boolean profileExists(String email) {
        return repository.findByEmail(email).isPresent();
    }

    /**
     * Convert UserProfileEntity to UserProfileDTO
     */
    private ProfileDTO toDTO(ProfileEntity entity) {
        List<QuoteDTO> quoteDTOs = entity.getQuotes().stream()
                .map(this::quoteEntityToDTO)
                .toList();

        return new ProfileDTO(
                entity.getId(),
                entity.getEmail(),
                quoteDTOs,
                entity.getCreatedDate(),
                entity.getLastModified()
        );
    }

    /**
     * Convert QuoteEntity to QuoteDTO
     */
    private QuoteDTO quoteEntityToDTO(QuoteEntity entity) {
        return new QuoteDTO(
                entity.getQuote(),
                entity.getCreatedDate(),
                entity.getLastModified(),
                entity.getTags().stream()
                        .map(tag -> new TagDTO(tag.getId(), tag.getName()))
                        .toList()
        );
    }

    /**
     * Convert UserProfileDTO to UserProfileEntity
     */
    public ProfileEntity toEntity(ProfileDTO dto) {
        ProfileEntity entity = new ProfileEntity();
        entity.setEmail(dto.getEmail());
        return entity;
    }
}


