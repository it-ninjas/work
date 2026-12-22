package ch.sbb.tafy.quote.v8.service;

import ch.sbb.tafy.quote.v8.persistence.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service("userServiceV8")
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Create a new user
     */
    public UserDTO createUser(String username, String password) {
        return createUser(username, password, "ROLE_USER");
    }

    /**
     * Create a new user with a specific role
     */
    public UserDTO createUser(String username, String password, String role) {
        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username already exists: " + username);
        }

        UserEntity entity = new UserEntity(username, password);
        return toDTO(userRepository.save(entity));
    }


    /**
     * Get all users
     */
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    /**
     * Get a user by ID
     */
    public Optional<UserDTO> getUserById(Long id) {
        return userRepository.findById(id).map(this::toDTO);
    }

    /**
     * Get a user by username
     */
    public Optional<UserDTO> getUserByUsername(String username) {
        return userRepository.findByUsername(username).map(this::toDTO);
    }

    /**
     * Update a user
     */
    public UserDTO updateUser(Long id, String username, Boolean enabled, String role) {
        UserEntity entity = userRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("User not found with id: " + id));

        // Check if new username is already taken by another user
        if (!entity.getUsername().equals(username) && userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username already exists: " + username);
        }

        entity.setUsername(username);
        entity.setEnabled(enabled);
        return toDTO(userRepository.save(entity));
    }

    /**
     * Update user password
     */
    public void updatePassword(Long id, String newPassword) {
        UserEntity entity = userRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("User not found with id: " + id));

        entity.setPassword(newPassword);
        userRepository.save(entity);
    }

    /**
     * Enable or disable a user
     */
    public void setUserEnabled(Long id, Boolean enabled) {
        UserEntity entity = userRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("User not found with id: " + id));

        entity.setEnabled(enabled);
        userRepository.save(entity);
    }

    /**
     * Delete a user by ID
     */
    public void deleteUser(Long id) {
        UserEntity entity = userRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("User not found with id: " + id));
        userRepository.delete(entity);
    }

    /**
     * Delete a user by username
     */
    public void deleteUserByUsername(String username) {
        UserEntity entity = userRepository.findByUsername(username)
                .orElseThrow(() -> new NoSuchElementException("User not found with username: " + username));
        userRepository.delete(entity);
    }

    /**
     * Check if a user exists by username
     */
    public boolean userExists(String username) {
        return userRepository.existsByUsername(username);
    }

    /**
     * Promote a user with ROLE_USER to ROLE_ADMINISTRATOR
     */
    public UserDTO promoteUserToAdministrator(Long id) {
        UserEntity entity = userRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("User not found with id: " + id));

/*        if (!entity.getRole().equals("ROLE_USER")) {
            throw new IllegalStateException("User must have ROLE_USER to be promoted. Current role: " + entity.getRole());
        }

        entity.setRole("ROLE_ADMINISTRATOR");*/
        return toDTO(userRepository.save(entity));
    }

    /**
     * Promote a user by username to ROLE_ADMINISTRATOR
     */
    public UserDTO promoteUserToAdministrator(String username) {
        UserEntity entity = userRepository.findByUsername(username)
                .orElseThrow(() -> new NoSuchElementException("User not found with username: " + username));

/*        if (!entity.getRole().equals("ROLE_USER")) {
            throw new IllegalStateException("User must have ROLE_USER to be promoted. Current role: " + entity.getRole());
        }

        entity.setRole("ROLE_ADMINISTRATOR");*/
        return toDTO(userRepository.save(entity));
    }

    /**
     * Convert UserEntity to UserDTO
     */
    private UserDTO toDTO(UserEntity entity) {
        return new UserDTO(
                entity.getUsername(),
                entity.getEnabled(),
                entity.getProfile() != null ? new ProfileDTO(
                        entity.getProfile().getId(),
                        entity.getProfile().getEmail()
                ) : null
        );
    }

    /**
     * Convert UserDTO to UserEntity
     */
    public UserEntity toEntity(UserDTO dto) {
        UserEntity entity = new UserEntity();
        entity.setUsername(dto.getUsername());
        entity.setPassword(dto.getPassword());
        entity.setEnabled(dto.getEnabled());
        return entity;
    }
}




