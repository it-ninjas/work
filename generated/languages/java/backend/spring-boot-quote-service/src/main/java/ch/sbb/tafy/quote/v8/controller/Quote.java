package ch.sbb.tafy.quote.v8.controller;

import ch.sbb.tafy.quote.v8.service.QuoteDTO;
import ch.sbb.tafy.quote.v8.service.QuoteService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.security.Principal;
import java.util.List;

@RestController("quoteV8")
@RequestMapping("/v8/quote")
@Slf4j
public class Quote {

    private final QuoteService quoteCachingService;

    public Quote(QuoteService quoteCachingService) {
        this.quoteCachingService = quoteCachingService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<List<QuoteDTO>> getAllQuotes(Principal principal) {
        log.info("All quotes requested");
        log.info("Principal: {}", principal != null ? principal.getName() : "null");
        log.debug(quoteCachingService.getQuoteCache().toString());

        return ResponseEntity.ok(quoteCachingService.getQuoteCache());
    }

    @GetMapping("/{quote}")
    public ResponseEntity<QuoteDTO> getQuote(@PathVariable String quote) {
        log.info("Get quote requested {}", quote);

        return ResponseEntity.ok(quoteCachingService.findQuote(quote));
    }

    @GetMapping("/query")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<QuoteDTO> getQuoteWithQueryParam(@RequestParam String quote) {
        log.info("Get quote requested {}", quote);

        return ResponseEntity.ok(quoteCachingService.findQuote(quote));
    }

    @PutMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<QuoteDTO> updateQuote(@RequestBody QuoteDTO request) {
        log.info("Update quote requested {}", request.getQuote());
        log.debug(request.toString());
        return ResponseEntity.ok(quoteCachingService.updateCachedQuote(request));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<QuoteDTO> createQuote(@RequestBody QuoteDTO request, Principal principal) {
        String user = principal.getName();
        log.info("Create quote requested by user {}: {}", user, request.getQuote());
        return ResponseEntity.ok(quoteCachingService.cacheQuote(request, user));
    }

    @DeleteMapping("/{name}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<Void> deleteQuote(@PathVariable String name, Principal principal) {
        String quote = "";
        try {
            quote = URLDecoder.decode( name, "UTF-8" );
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }

        log.info("Delete quote requested {} by {}", quote, principal.getName());
        quoteCachingService.deleteIfUserIsOwner(quote, principal.getName());
        return ResponseEntity.noContent().build();
    }

}
