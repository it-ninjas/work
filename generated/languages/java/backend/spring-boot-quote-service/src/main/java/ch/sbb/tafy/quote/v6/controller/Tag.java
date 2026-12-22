package ch.sbb.tafy.quote.v6.controller;

import ch.sbb.tafy.quote.v6.service.TagDTO;
import ch.sbb.tafy.quote.v6.service.TagService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("tagV6")
@RequestMapping("/v6/tag")
public class Tag {

    private final TagService tagService;

    public Tag(TagService tagService) {
        this.tagService = tagService;
    }

    @GetMapping
    public ResponseEntity<List<TagDTO>> getAllTags() {
        return ResponseEntity.ok(tagService.getAllTags());
    }

    @PostMapping
    public ResponseEntity<TagDTO> createTag(@RequestBody TagDTO request) {
        if (request.getName() == null || request.getName().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        if (tagService.tagExists(request.getName())) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(tagService.createTag(request.getName()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTag(@PathVariable Long id) {
        try {
            tagService.deleteTag(id);
            return ResponseEntity.noContent().build();
        } catch (java.util.NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

