package ch.sbb.tafy.quote.v6.controller;

import ch.sbb.tafy.quote.v6.service.QuoteDTO;
import ch.sbb.tafy.quote.v6.service.QuoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("quoteV6")
@RequestMapping("/v6/quote")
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
        return ResponseEntity.ok(quoteCachingService.findQuote(quote));
    }

    @GetMapping("/query")
    public ResponseEntity<QuoteDTO> getQuoteWithQueryParam(@RequestParam String quote) {
        return ResponseEntity.ok(quoteCachingService.findQuote(quote));
    }

    @PutMapping
    public ResponseEntity<QuoteDTO> updateQuote(@RequestBody QuoteDTO request) {
        return ResponseEntity.ok(quoteCachingService.updateCachedQuote(request));
    }

    @PostMapping
    public ResponseEntity<QuoteDTO> createQuote(@RequestBody QuoteDTO request) {
        return ResponseEntity.ok(quoteCachingService.cacheQuote(request));
    }

    @DeleteMapping("/{name}")
    public ResponseEntity<Void> deleteQuote(@PathVariable String name) {

        quoteCachingService.deleteCachedName(name);
        return ResponseEntity.noContent().build();
    }

}
