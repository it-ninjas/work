package ch.sbb.tafy.quote.v3;

import java.time.LocalDateTime;

public class QuoteDTO {
    private String quote;
    private LocalDateTime lastModified;

    // no-arg constructor for Jackson
    public QuoteDTO() {
    }

    public QuoteDTO(String quote, LocalDateTime lastModified) {
        this.quote = quote;
        this.lastModified = lastModified;
    }

    public QuoteDTO(String quote) {
        this.quote = quote;
        this.lastModified = LocalDateTime.now();
    }

    public String getQuote() {
        return quote;
    }

    public LocalDateTime getLastModified() {
        return lastModified;
    }

    public void setQuote(String quote) {
        this.quote = quote;
    }

    public void setLastModified(LocalDateTime lastModified) {
        this.lastModified = lastModified;
    }
}
