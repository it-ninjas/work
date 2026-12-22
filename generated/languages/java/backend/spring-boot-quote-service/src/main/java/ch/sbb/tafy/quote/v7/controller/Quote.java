package ch.sbb.tafy.quote.v7.controller;

import ch.sbb.tafy.quote.v7.service.QuoteDTO;
import ch.sbb.tafy.quote.v7.service.QuoteService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("quoteV7")
@RequestMapping("/v7/quote")
public class Quote {

    private static final Logger log = LoggerFactory.getLogger(Quote.class);

    private final QuoteService quoteCachingService;

    public Quote(QuoteService quoteCachingService) {
        this.quoteCachingService = quoteCachingService;
    }

    @GetMapping
    public ResponseEntity<List<QuoteDTO>> getAllQuotes() {
        log.info("All quotes requested");
        log.debug(quoteCachingService.getQuoteCache().toString());

        return ResponseEntity.ok(quoteCachingService.getQuoteCache());
    }

    @GetMapping("/{quote}")
    public ResponseEntity<QuoteDTO> getQuote(@PathVariable String quote) {
        log.info("Get quote requested {}", quote);

        return ResponseEntity.ok(quoteCachingService.findQuote(quote));
    }

    @GetMapping("/query")
    public ResponseEntity<QuoteDTO> getQuoteWithQueryParam(@RequestParam String quote) {
        log.info("Get quote requested {}", quote);

        return ResponseEntity.ok(quoteCachingService.findQuote(quote));
    }

    @PutMapping
    public ResponseEntity<QuoteDTO> updateQuote(@RequestBody QuoteDTO request) {
        log.info("Update quote requested {}", request.getQuote());
        log.debug(request.toString());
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
