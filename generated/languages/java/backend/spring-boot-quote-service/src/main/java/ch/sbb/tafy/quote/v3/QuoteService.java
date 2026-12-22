package ch.sbb.tafy.quote.v3;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service("quoteServiceV3")
public class QuoteService {
    private final List<Map<String, LocalDateTime>> quoteCache = new ArrayList<>();

    public List<QuoteDTO> getQuoteCache() {
        List<QuoteDTO> quotesDTOList = new ArrayList<>();
        for (Map<String, LocalDateTime> entry : quoteCache) {
            for (Map.Entry<String, LocalDateTime> nameEntry : entry.entrySet()) {
                quotesDTOList.add(new QuoteDTO(nameEntry.getKey(), nameEntry.getValue()));
            }
        }

        return quotesDTOList;
    }

    public Optional<QuoteDTO> findQuote(String quote) {
        return quoteCache.stream()
                .filter(entry -> entry.containsKey(quote))
                .findFirst()
                .map(entry -> new QuoteDTO(quote, entry.get(quote)));
    }

    public QuoteDTO cacheQuote(String quote) {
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

    public QuoteDTO updateCachedQuote(String quote) {
        quoteCache.stream()
                .filter(entry -> entry.containsKey(quote))
                .findFirst()
                .ifPresent(entry -> entry.put(quote, LocalDateTime.now()));

        return findQuote(quote).get();
    }

    public void deleteCachedName(String quote) {
        quoteCache.removeIf(entry -> entry.containsKey(quote));
    }
}
