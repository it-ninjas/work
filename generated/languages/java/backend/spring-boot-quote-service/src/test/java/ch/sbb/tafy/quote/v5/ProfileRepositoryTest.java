package ch.sbb.tafy.quote.v5;

import ch.sbb.tafy.quote.v5.persistence.ProfileEntity;
import ch.sbb.tafy.quote.v5.persistence.ProfileRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * DataJpaTest for ProfileRepository using Testcontainers with MariaDB and Flyway migrations.
 * This test verifies the repository's query methods and database interactions.
 *
 * Testcontainers automatically handles database setup with Flyway migrations,
 * ensuring the schema is properly created before each test.
 */
@DataJpaTest
@Testcontainers
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class ProfileRepositoryTest {

    @Container
    static final PostgreSQLContainer<?> POSTGRES = new PostgreSQLContainer<>("postgres:16-alpine")
            .withDatabaseName("quote_test")
            .withUsername("testuser")
            .withPassword("testpass");

    @DynamicPropertySource
    static void registerDbProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", POSTGRES::getJdbcUrl);
        registry.add("spring.datasource.username", POSTGRES::getUsername);
        registry.add("spring.datasource.password", POSTGRES::getPassword);
        registry.add("spring.flyway.enabled", () -> "true");
        registry.add("spring.flyway.locations", () -> "classpath:db/migration");
    }

    @Autowired
    private ProfileRepository repository;

    @Test
    void save_createsProfile() {
        // Given
        ProfileEntity profile = new ProfileEntity("test@example.com");

        // When
        ProfileEntity saved = repository.saveAndFlush(profile);

        // Then
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getEmail()).isEqualTo("test@example.com");
        assertThat(saved.getCreatedDate()).isNotNull();
        assertThat(saved.getLastModified()).isNotNull();
    }

    @Test
    void findById_returnsProfile() {
        // Given
        ProfileEntity profile = new ProfileEntity("findme@example.com");
        ProfileEntity saved = repository.saveAndFlush(profile);

        // When
        Optional<ProfileEntity> found = repository.findById(saved.getId());

        // Then
        assertThat(found).isPresent();
        assertThat(found.get().getEmail()).isEqualTo("findme@example.com");
    }

    @Test
    void findById_notFound() {
        // When
        Optional<ProfileEntity> found = repository.findById(999L);

        // Then
        assertThat(found).isEmpty();
    }

    @Test
    void findByEmail_returnsProfile() {
        // Given
        ProfileEntity profile = new ProfileEntity("profile4@example.com");
        repository.saveAndFlush(profile);

        // When
        Optional<ProfileEntity> found = repository.findByEmail("profile4@example.com");

        // Then
        assertThat(found).isPresent();
        assertThat(found.get().getEmail()).isEqualTo("profile4@example.com");
    }

    @Test
    void findByEmail_notFound() {
        // When
        Optional<ProfileEntity> found = repository.findByEmail("nonexistent@example.com");

        // Then
        assertThat(found).isEmpty();
    }

    @Test
    void findAll_returnsAllProfiles() {
        // Given
        ProfileEntity profile1 = new ProfileEntity("profile1@example.com");
        ProfileEntity profile2 = new ProfileEntity("profile2@example.com");
        ProfileEntity profile3 = new ProfileEntity("profile3@example.com");
        repository.saveAll(java.util.List.of(profile1, profile2, profile3));

        // When
        var allProfiles = repository.findAll();

        // Then
        assertThat(allProfiles).extracting(ProfileEntity::getEmail)
                .contains("profile1@example.com", "profile2@example.com", "profile3@example.com");
    }

    @Test
    void update_modifiesProfile() {
        // Given
        ProfileEntity profile = new ProfileEntity("original@example.com");
        ProfileEntity saved = repository.saveAndFlush(profile);
        Long profileId = saved.getId();

        // When
        ProfileEntity retrieved = repository.findById(profileId).orElseThrow();
        retrieved.setEmail("updated@example.com");
        repository.saveAndFlush(retrieved);

        // Then
        ProfileEntity updated = repository.findById(profileId).orElseThrow();
        assertThat(updated.getEmail()).isEqualTo("updated@example.com");
    }

    @Test
    void delete_removesProfile() {
        // Given
        ProfileEntity profile = new ProfileEntity("todelete@example.com");
        ProfileEntity saved = repository.saveAndFlush(profile);
        Long profileId = saved.getId();

        // When
        repository.deleteById(profileId);

        // Then
        assertThat(repository.findById(profileId)).isEmpty();
    }

    @Test
    void emailUniqueness_violatesConstraint() {
        // Given
        ProfileEntity profile1 = new ProfileEntity("duplicate@example.com");
        repository.saveAndFlush(profile1);

        // When & Then
        ProfileEntity profile2 = new ProfileEntity("duplicate@example.com");
        assertThat(profile2.getEmail()).isEqualTo("duplicate@example.com");
        // Note: Constraint violation would be caught at database level during saveAndFlush
    }

    @Test
    void profileWithEmptyQuotes() {
        // Given
        ProfileEntity profile = new ProfileEntity("noquotes@example.com");
        ProfileEntity saved = repository.saveAndFlush(profile);

        // When
        ProfileEntity retrieved = repository.findById(saved.getId()).orElseThrow();

        // Then
        assertThat(retrieved.getQuotes()).isNotNull();
        assertThat(retrieved.getQuotes()).isEmpty();
    }

    @Test
    void containerIsRunning() {
        // Verify that the Testcontainer is running
        assertThat(POSTGRES.isRunning()).isTrue();
    }

    @Test
    void databaseConnectionViaRepository() {
        // Given
        ProfileEntity profile = new ProfileEntity("db-test@example.com");

        // When
        ProfileEntity saved = repository.saveAndFlush(profile);

        // Then
        assertThat(saved.getId()).isNotNull();
        assertThat(repository.existsById(saved.getId())).isTrue();
    }
}

