package ch.sbb.tafy.quote.v2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController("quoteV2")
@RequestMapping("/v2/quote")
public class Quote {

    private final QuoteService quoteCachingService;

    @Autowired
    public Quote(QuoteService quoteCachingService) {
        this.quoteCachingService = quoteCachingService;
        quoteCachingService.cacheQuote("Alice");
        quoteCachingService.cacheQuote("Bob");
    }

    @GetMapping
    public ResponseEntity<List<Map<String, LocalDateTime>>> getAllQuotes() {
        return ResponseEntity.ok(quoteCachingService.getQuoteCache());
    }

    @GetMapping("/{name}")
    public ResponseEntity<Map<String, LocalDateTime>> getQuote(@PathVariable String name) {
        return quoteCachingService.findQuote(name)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/query")
    public ResponseEntity<Map<String, LocalDateTime>> getQuoeWithQueryParam(@RequestParam String name) {
        return quoteCachingService.findQuote(name)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping
    public ResponseEntity<Map<String, LocalDateTime>> updateQuote(@RequestBody Map<String, String> request) {
        String name = request.get("name");

        if (!quoteCachingService.findQuote(name).isPresent()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(quoteCachingService.updateCachedQuote(name));
    }

    @PostMapping
    public ResponseEntity<Map<String, LocalDateTime>> createQuote(@RequestBody Map<String, String> request) {
        String name = request.get("name");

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

        quoteCachingService.deleteCachedQuote(name);
        return ResponseEntity.noContent().build();
    }

}
