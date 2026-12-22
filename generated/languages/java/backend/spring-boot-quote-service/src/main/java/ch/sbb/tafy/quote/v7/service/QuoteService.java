package ch.sbb.tafy.quote.v7.service;

import ch.sbb.tafy.quote.v7.exception.InvalidRequestException;
import ch.sbb.tafy.quote.v7.exception.ResourceAlreadyExistsException;
import ch.sbb.tafy.quote.v7.exception.ResourceNotFoundException;
import ch.sbb.tafy.quote.v7.persistence.QuoteEntity;
import ch.sbb.tafy.quote.v7.persistence.QuoteRepository;
import ch.sbb.tafy.quote.v7.persistence.TagEntity;
import ch.sbb.tafy.quote.v7.persistence.TagRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service("quoteServiceV7")
public class QuoteService {
    private final QuoteRepository repository;
    private final TagRepository tagRepository;

    public QuoteService(QuoteRepository repository, TagRepository tagRepository) {
        this.repository = repository;
        this.tagRepository = tagRepository;
    }

    public List<QuoteDTO> getQuoteCache() {
        return repository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    public QuoteDTO findQuote(String quote) {
        return findEntityByQuote(quote)
                .map(this::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Quote", quote));
    }

    public QuoteDTO cacheQuote(String quote) {
        return cacheQuote(new QuoteDTO(quote));
    }

    public QuoteDTO cacheQuote(QuoteDTO request) {
        if (request.getQuote() == null || request.getQuote().trim().isEmpty()) {
            throw new InvalidRequestException("Quote text cannot be empty");
        }

        if (cacheContainsQuote(request.getQuote())) {
            throw new ResourceAlreadyExistsException("Quote", request.getQuote());
        }

        QuoteEntity entity = new QuoteEntity();
        entity.setQuote(request.getQuote());
        entity.setTags(resolveTags(request.getTags()));
        return toDTO(repository.save(entity));
    }

    public boolean cacheContainsQuote(String quote) {
        return findEntityByQuote(quote).isPresent();
    }

    public QuoteDTO updateCachedQuote(String quote) {
        QuoteEntity entity = findEntityByQuote(quote)
                .orElseThrow(() -> new ResourceNotFoundException("Quote", quote));
        entity.setLastModified(LocalDateTime.now());
        return toDTO(repository.save(entity));
    }

    public QuoteDTO updateCachedQuote(QuoteDTO request) {
        if (request.getQuote() == null || request.getQuote().trim().isEmpty()) {
            throw new InvalidRequestException("Quote text cannot be empty");
        }

        QuoteEntity entity = findEntityByQuote(request.getQuote())
                .orElseThrow(() -> new ResourceNotFoundException("Quote", request.getQuote()));
        entity.setLastModified(LocalDateTime.now());
        entity.setTags(resolveTags(request.getTags()));
        return toDTO(repository.save(entity));
    }

    public void deleteCachedName(String quote) {
        List<QuoteEntity> matches = repository.findAll().stream()
                .filter(entity -> Objects.equals(entity.getQuote(), quote))
                .toList();

        if (matches.isEmpty()) {
            throw new ResourceNotFoundException("Quote", quote);
        }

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
        List<TagDTO> tags = entity.getTags().stream()
                .map(tag -> new TagDTO(tag.getId(), tag.getName()))
                .toList();
        return new QuoteDTO(entity.getQuote(), entity.getCreatedDate(), entity.getLastModified(), tags);
    }

    private Optional<QuoteEntity> findEntityByQuote(String quote) {
        return repository.findAll().stream()
                .filter(entity -> Objects.equals(entity.getQuote(), quote))
                .findFirst();
    }

    private Set<TagEntity> resolveTags(List<TagDTO> tagDtos) {
        if (tagDtos == null || tagDtos.isEmpty()) {
            return Set.of();
        }

        return tagDtos.stream()
                .map(TagDTO::getName)
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(name -> !name.isEmpty())
                .map(this::findOrCreateTag)
                .collect(Collectors.toSet());
    }

    private TagEntity findOrCreateTag(String name) {
        return tagRepository.findByName(name)
                .orElseGet(() -> tagRepository.save(new TagEntity(name)));
    }
}
