package ch.sbb.tafy.quote.v7.service;

import ch.sbb.tafy.quote.v7.persistence.TagEntity;
import ch.sbb.tafy.quote.v7.persistence.TagRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service("tagServiceV7")
public class TagService {
    private final TagRepository repository;

    public TagService(TagRepository repository) {
        this.repository = repository;
    }

    public TagDTO createTag(String name) {
        if (repository.findByName(name).isPresent()) {
            throw new IllegalArgumentException("Tag already exists: " + name);
        }
        TagEntity entity = new TagEntity(name);
        return toDTO(repository.save(entity));
    }

    public List<TagDTO> getAllTags() {
        return repository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    public Optional<TagDTO> getTagById(Long id) {
        return repository.findById(id).map(this::toDTO);
    }

    public Optional<TagDTO> getTagByName(String name) {
        return repository.findByName(name).map(this::toDTO);
    }

    public TagDTO updateTag(Long id, String name) {
        TagEntity entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Tag not found with id: " + id));

        if (!entity.getName().equals(name) && repository.findByName(name).isPresent()) {
            throw new IllegalArgumentException("Tag already exists: " + name);
        }

        entity.setName(name);
        return toDTO(repository.save(entity));
    }

    public void deleteTag(Long id) {
        TagEntity entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Tag not found with id: " + id));
        repository.delete(entity);
    }

    public void deleteTagByName(String name) {
        TagEntity entity = repository.findByName(name)
                .orElseThrow(() -> new NoSuchElementException("Tag not found with name: " + name));
        repository.delete(entity);
    }

    public boolean tagExists(String name) {
        return repository.findByName(name).isPresent();
    }

    public TagDTO toDTO(TagEntity entity) {
        if (entity == null) return null;
        return new TagDTO(entity.getId(), entity.getName());
    }

    public TagEntity toEntity(TagDTO dto) {
        if (dto == null) return null;
        TagEntity entity = new TagEntity();
        entity.setName(dto.getName());
        return entity;
    }
}

