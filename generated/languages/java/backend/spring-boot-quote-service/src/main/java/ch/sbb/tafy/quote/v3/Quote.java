package ch.sbb.tafy.quote.v3;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("quoteV3")
@RequestMapping("/v3/quote")
public class Quote {

    private final QuoteService quoteCachingService;

    public Quote(QuoteService quoteCachingService) {
        this.quoteCachingService = quoteCachingService;
        quoteCachingService.cacheQuote("Alice");
        quoteCachingService.cacheQuote("Bob");
    }

    @GetMapping
    public ResponseEntity<List<QuoteDTO>> getAllQuotes() {
        return ResponseEntity.ok(quoteCachingService.getQuoteCache());
    }

    @GetMapping("/{name}")
    public ResponseEntity<QuoteDTO> getQuote(@PathVariable String name) {
        return quoteCachingService.findQuote(name)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/query")
    public ResponseEntity<QuoteDTO> getQuoeWithQueryParam(@RequestParam String name) {
        return quoteCachingService.findQuote(name)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping
    public ResponseEntity<QuoteDTO> updateQuote(@RequestBody QuoteDTO request) {
        String name = request.getQuote();

        if (!quoteCachingService.findQuote(name).isPresent()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(quoteCachingService.updateCachedQuote(name));
    }

    @PostMapping
    public ResponseEntity<QuoteDTO> createQuote(@RequestBody QuoteDTO request) {
        String name = request.getQuote();

        if (quoteCachingService.findQuote(name).isPresent()) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(quoteCachingService.cacheQuote(name));
    }

    @DeleteMapping("/{name}")
    public ResponseEntity<Void> deleteQuote(@PathVariable String name) {
        if (!quoteCachingService.findQuote(name).isPresent()) {
            return ResponseEntity.notFound().build();
        }

        quoteCachingService.deleteCachedName(name);
        return ResponseEntity.noContent().build();
    }
}
