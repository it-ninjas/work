package ch.sbb.tafy.quote.v8.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ProfileDTO {
    private Long id;
    private String email;
    private List<QuoteDTO> quotes;
    private LocalDateTime created;
    private LocalDateTime lastModified;

    // No-arg constructor for Jackson
    public ProfileDTO() {
        this.quotes = new ArrayList<>();
    }

    public ProfileDTO(Long id, String email) {
        this.id = id;
        this.email = email;
        this.quotes = new ArrayList<>();
    }

    public ProfileDTO(Long id, String email, List<QuoteDTO> quotes, LocalDateTime created, LocalDateTime lastModified) {
        this.id = id;
        this.email = email;
        this.quotes = quotes != null ? quotes : new ArrayList<>();
        this.created = created;
        this.lastModified = lastModified;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<QuoteDTO> getQuotes() {
        return quotes;
    }

    public void setQuotes(List<QuoteDTO> quotes) {
        this.quotes = quotes != null ? quotes : new ArrayList<>();
    }

    public LocalDateTime getCreated() {
        return created;
    }

    public void setCreated(LocalDateTime created) {
        this.created = created;
    }

    public LocalDateTime getLastModified() {
        return lastModified;
    }

    public void setLastModified(LocalDateTime lastModified) {
        this.lastModified = lastModified;
    }
}

