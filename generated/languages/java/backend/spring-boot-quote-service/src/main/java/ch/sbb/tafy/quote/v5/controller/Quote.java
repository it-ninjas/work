package ch.sbb.tafy.quote.v5.controller;

import ch.sbb.tafy.quote.v5.service.QuoteService;
import ch.sbb.tafy.quote.v5.service.QuoteDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("quoteV5")
@RequestMapping("/v5/quote")
public class Quote {

    private final QuoteService quoteCachingService;

    public Quote(QuoteService quoteCachingService) {
        this.quoteCachingService = quoteCachingService;
    }

    @GetMapping
    public ResponseEntity<List<QuoteDTO>> getAllQuotes() {
        return ResponseEntity.ok(quoteCachingService.getQuoteCache());
    }

    @GetMapping("/{quote}")
    public ResponseEntity<QuoteDTO> getQuote(@PathVariable String quote) {
        return quoteCachingService.findQuote(quote)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/query")
    public ResponseEntity<QuoteDTO> getQuoeWithQueryParam(@RequestParam String quote) {
        return quoteCachingService.findQuote(quote)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping
    public ResponseEntity<QuoteDTO> updateQuote(@RequestBody QuoteDTO request) {
        String name = request.getQuote();

        if (!quoteCachingService.findQuote(name).isPresent()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(quoteCachingService.updateCachedQuote(request));
    }

    @PostMapping
    public ResponseEntity<QuoteDTO> createQuote(@RequestBody QuoteDTO request) {
        String name = request.getQuote();

        if (quoteCachingService.findQuote(name).isPresent()) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(quoteCachingService.cacheQuote(request));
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
