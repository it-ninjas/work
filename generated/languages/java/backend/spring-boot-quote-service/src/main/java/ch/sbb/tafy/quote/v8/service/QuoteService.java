package ch.sbb.tafy.quote.v8.service;

import ch.sbb.tafy.quote.v8.exception.InvalidRequestException;
import ch.sbb.tafy.quote.v8.exception.ResourceAlreadyExistsException;
import ch.sbb.tafy.quote.v8.exception.ResourceNotFoundException;
import ch.sbb.tafy.quote.v8.persistence.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service("quoteServiceV8")
@Slf4j
public class QuoteService {
    private final QuoteRepository repository;
    private final TagRepository tagRepository;
    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;


    public QuoteService(QuoteRepository repository, TagRepository tagRepository, UserRepository userRepository, ProfileRepository profileRepository) {
        this.repository = repository;
        this.tagRepository = tagRepository;
		this.userRepository = userRepository;
		this.profileRepository = profileRepository;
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

    public QuoteDTO cacheQuote(String quote, String user) {
        return cacheQuote(new QuoteDTO(quote), user);
    }

    public QuoteDTO cacheQuote(QuoteDTO request, String user) {
        if (request.getQuote() == null || request.getQuote().trim().isEmpty()) {
            throw new InvalidRequestException("Quote text cannot be empty");
        }

        if (cacheContainsQuote(request.getQuote())) {
            throw new ResourceAlreadyExistsException("Quote", request.getQuote());
        }

        UserEntity userEntity = userRepository.findByUsername(user)
                .orElseThrow(() -> new ResourceNotFoundException("User", user));
        log.info("=================================================");
        log.info("Found user {}", userEntity.getUsername());
        log.info("=================================================");
        ProfileEntity profileEntity = profileRepository.findByUser(userEntity)
                .orElseThrow(() -> new ResourceNotFoundException("Profile", user));

        QuoteEntity entity = new QuoteEntity();
        entity.setUserProfile(profileEntity);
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

    @Transactional
    public void deleteIfUserIsOwner(String quote, String user) {

        UserEntity userEntity = userRepository.findByUsername(user)
                .orElseThrow(() -> new ResourceNotFoundException("User", user));

        ProfileEntity profileEntity = userEntity.getProfile();

        List<QuoteEntity> matches = repository.findAll().stream()
                .filter(entity -> Objects.equals(entity.getQuote(), quote))
                .toList();


        if(matches.isEmpty()) {
            log.debug("Could not find quote {} for deletion", quote);
            throw new ResourceNotFoundException("Quote", quote);
        }

        if(matches.size() > 1) {
            log.debug("Found multiple quotes for deletion {}", quote);
            throw new InvalidRequestException("Multiple quotes found with the same text, cannot determine ownership");
        }

        if(!matches.get(0).getUserProfile().equals(profileEntity)) {
            log.debug("User {} is not the owner of the quote {}", user, quote);
            throw new InvalidRequestException("User is not the owner of the quote and cannot delete it");
        }

        log.info("Deleted quote {}", quote);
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
