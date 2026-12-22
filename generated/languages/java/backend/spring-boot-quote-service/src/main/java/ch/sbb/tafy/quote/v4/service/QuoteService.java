package ch.sbb.tafy.quote.v4.service;

import ch.sbb.tafy.quote.v4.persistence.QuoteEntity;
import ch.sbb.tafy.quote.v4.persistence.QuoteRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;

@Service("quoteServiceV4")
public class QuoteService {
    private final QuoteRepository repository;

    public QuoteService(QuoteRepository repository) {
        this.repository = repository;
    }

    public List<QuoteDTO> getQuoteCache() {
        return repository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    public Optional<QuoteDTO> findQuote(String quote) {
        return findEntityByQuote(quote).map(this::toDTO);
    }

    public QuoteDTO cacheQuote(String quote) {
        QuoteEntity entity = new QuoteEntity();
        entity.setQuote(quote);
        return toDTO(repository.save(entity));
    }

    public boolean cacheContainsQuote(String quote) {
        return findEntityByQuote(quote).isPresent();
    }

    public QuoteDTO updateCachedQuote(String quote) {
        QuoteEntity entity = findEntityByQuote(quote)
                .orElseThrow(() -> new NoSuchElementException("Quote not found: " + quote));
        entity.setLastModified(LocalDateTime.now());
        return toDTO(repository.save(entity));
    }

    public void deleteCachedName(String quote) {
        List<QuoteEntity> matches = repository.findAll().stream()
                .filter(entity -> Objects.equals(entity.getQuote(), quote))
                .toList();
        repository.deleteAll(matches);
    }

    public static QuoteEntity fromDTO(QuoteDTO dto) {
        if (dto == null) return null;
        QuoteEntity entity = new QuoteEntity();
        entity.setQuote(dto.getQuote());
        if (dto.getLastModified() != null) {
            entity.setLastModified(dto.getLastModified());
        }
        return entity;
    }

    public QuoteDTO toDTO(QuoteEntity entity) {
        if (entity == null) return null;
        return new QuoteDTO(entity.getQuote(), entity.getCreatedDate(), entity.getLastModified());
    }

    private Optional<QuoteEntity> findEntityByQuote(String quote) {
        return repository.findAll().stream()
                .filter(entity -> Objects.equals(entity.getQuote(), quote))
                .findFirst();
    }
}
