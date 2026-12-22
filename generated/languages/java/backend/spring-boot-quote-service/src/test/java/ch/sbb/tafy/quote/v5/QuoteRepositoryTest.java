package ch.sbb.tafy.quote.v5;

import ch.sbb.tafy.quote.v5.persistence.ProfileEntity;
import ch.sbb.tafy.quote.v5.persistence.ProfileRepository;
import ch.sbb.tafy.quote.v5.persistence.QuoteEntity;
import ch.sbb.tafy.quote.v5.persistence.QuoteRepository;
import ch.sbb.tafy.quote.v5.persistence.TagEntity;
import ch.sbb.tafy.quote.v5.persistence.TagRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.Set;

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
    private QuoteRepository quoteRepository;

    @Autowired
    private ProfileRepository profileRepository;

    @Autowired
    private TagRepository tagRepository;

    @Test
    void save_persistsQuoteWithTags() {
        ProfileEntity profile = profileRepository.saveAndFlush(new ProfileEntity("tagged@example.com"));
        TagEntity javaTag = tagRepository.saveAndFlush(new TagEntity("java"));
        TagEntity springTag = tagRepository.saveAndFlush(new TagEntity("spring"));

        QuoteEntity quote = new QuoteEntity();
        quote.setQuote("Tagged quote");
        quote.setUserProfile(profile);
        quote.setTags(Set.of(javaTag, springTag));

        QuoteEntity saved = quoteRepository.saveAndFlush(quote);

        QuoteEntity reloaded = quoteRepository.findById(saved.getId()).orElseThrow();
        assertThat(reloaded.getTags())
                .extracting(TagEntity::getName)
                .containsExactlyInAnyOrder("java", "spring");
    }
}

