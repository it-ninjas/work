package ch.sbb.tafy.quote.v4.service;

import java.time.LocalDateTime;

public class QuoteDTO {
	private String quote;
	private LocalDateTime created;
	private LocalDateTime lastModified;

	// no-arg constructor for Jackson
	public QuoteDTO() {
	}

	public QuoteDTO(String quote, LocalDateTime created, LocalDateTime lastModified) {
		this.quote = quote;
		this.created = created;
		this.lastModified = lastModified;
	}

	public QuoteDTO(String quote) {
		this.quote = quote;
		this.created = LocalDateTime.now();
		this.lastModified = LocalDateTime.now();
	}

	public String getQuote() {
		return quote;
	}

	public LocalDateTime getCreated() {
		return created;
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
