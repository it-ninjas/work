package ch.sbb.tafy.quote.v1;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController("quoteV1")
@RequestMapping("/v1/quote")
public class Quote {

    List<Map<String, LocalDateTime>> quoteCache = new ArrayList<>();

    public Quote() {
        quoteCache.add(Map.of("Alice", LocalDateTime.now()));
        quoteCache.add(Map.of("Bob", LocalDateTime.now()));
    }

    @GetMapping
    public ResponseEntity<List<Map<String, LocalDateTime>>> getAllQuotes() {
        return ResponseEntity.ok(quoteCache);
    }

    @GetMapping("/{quote}")
    public ResponseEntity<Map<String, LocalDateTime>> getQuote(@PathVariable String quote) {
        return findQuote(quote)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/query")
    public ResponseEntity<Map<String, LocalDateTime>> getQuoeWithQueryParam(@RequestParam String quote) {
        cacheQuote(quote);
        return ResponseEntity.ok(findQuote(quote).get());
    }

    @PutMapping
    public ResponseEntity<Map<String, LocalDateTime>> updateQuote(@RequestBody Map<String, String> request) {
        String quote = request.get("quote");

        if (!cacheContainsQuote(quote)) {
            return ResponseEntity.notFound().build();
        }

        updateCachedQuote(quote);
        return ResponseEntity.ok(findQuote(quote).get());
    }

    @PostMapping
    public ResponseEntity<Map<String, LocalDateTime>> createQuote(@RequestBody Map<String, String> request) {
        String quote = request.get("quote");

        if (cacheContainsQuote(quote)) {
            return ResponseEntity.badRequest().build();
        }

        cacheQuote(quote);
        return ResponseEntity.accepted().build();
    }

    @DeleteMapping("/{quote}")
    public ResponseEntity<Void> deleteQuote(@PathVariable String quote) {
        if (!cacheContainsQuote(quote)) {
            return ResponseEntity.notFound().build();
        }

        deleteCachedQuote(quote);
        return ResponseEntity.noContent().build();
    }

    private void cacheQuote(String quote) {
        Map<String, LocalDateTime> cachedName = new HashMap<>();
        cachedName.put(quote, LocalDateTime.now());
        quoteCache.add(cachedName);
    }

    private void updateCachedQuote(String quote) {
        quoteCache.stream()
                .filter(entry -> entry.containsKey(quote))
                .findFirst()
                .ifPresent(entry -> entry.put(quote, LocalDateTime.now()));
    }

    private void deleteCachedQuote(String quote) {
        quoteCache.removeIf(entry -> entry.containsKey(quote));
    }

    private Optional<Map<String, LocalDateTime>> findQuote(String quote) {
        return quoteCache.stream()
                .filter(entry -> entry.containsKey(quote))
                .findFirst();
    }

    private boolean cacheContainsQuote(String quote) {
        return quoteCache.stream()
                .anyMatch(entry -> entry.containsKey(quote));
    }
}