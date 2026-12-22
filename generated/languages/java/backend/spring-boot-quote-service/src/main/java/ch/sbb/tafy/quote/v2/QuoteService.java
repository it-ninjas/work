package ch.sbb.tafy.quote.v2;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service("quoteServiceV2")
public class QuoteService {
    private final List<Map<String, LocalDateTime>> quoteCache = new ArrayList<>();

    public List<Map<String, LocalDateTime>> getQuoteCache() {
        return quoteCache;
    }

    public Optional<Map<String, LocalDateTime>> findQuote(String quote) {
        return quoteCache.stream()
                .filter(entry -> entry.containsKey(quote))
                .findFirst();
    }

    public Map<String, LocalDateTime> cacheQuote(String quote) {
        if (!cacheContainsQuote(quote)) {
            Map<String, LocalDateTime> cachedName = new HashMap<>();
            cachedName.put(quote, LocalDateTime.now());
            quoteCache.add(cachedName);
        }
        return findQuote(quote).get();
    }

    public boolean cacheContainsQuote(String quote) {
        return quoteCache.stream().anyMatch(entry -> entry.containsKey(quote));
    }

    public Map<String, LocalDateTime> updateCachedQuote(String quote) {
        quoteCache.stream()
                .filter(entry -> entry.containsKey(quote))
                .findFirst()
                .ifPresent(entry -> entry.put(quote, LocalDateTime.now()));

        return findQuote(quote).get();
    }

    public void deleteCachedQuote(String quote) {
        quoteCache.removeIf(entry -> entry.containsKey(quote));
    }
}
