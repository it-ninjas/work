package ch.sbb.tafy.quote.v4;

import ch.sbb.tafy.quote.v4.persistence.QuoteEntity;
import ch.sbb.tafy.quote.v4.persistence.QuoteRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Testcontainers
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class QuoteRepositoryTest {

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
    private QuoteRepository repository;

    @Test
    void save_setsCreatedAndLastModified() {
        QuoteEntity entity = new QuoteEntity();
        entity.setQuote("Test quote");

        QuoteEntity saved = repository.saveAndFlush(entity);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getCreatedDate()).isNotNull();
        assertThat(saved.getLastModified()).isNotNull();
        assertThat(saved.getLastModified()).isAfterOrEqualTo(saved.getCreatedDate());
    }

    @Test
    void findById_returnsEntity() {
        QuoteEntity entity = new QuoteEntity();
        entity.setQuote("Find me");
        QuoteEntity saved = repository.saveAndFlush(entity);

        assertThat(repository.findById(saved.getId())).contains(saved);
    }
}

