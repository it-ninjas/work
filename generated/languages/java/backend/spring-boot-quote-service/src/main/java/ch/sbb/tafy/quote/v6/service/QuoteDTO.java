package ch.sbb.tafy.quote.v6.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class QuoteDTO {
	private String quote;
	private LocalDateTime created;
	private LocalDateTime lastModified;
	private List<TagDTO> tags;

	// no-arg constructor for Jackson
	public QuoteDTO() {
		this.tags = new ArrayList<>();
	}

	public QuoteDTO(String quote, LocalDateTime created, LocalDateTime lastModified) {
		this.quote = quote;
		this.created = created;
		this.lastModified = lastModified;
		this.tags = new ArrayList<>();
	}

	public QuoteDTO(String quote, LocalDateTime created, LocalDateTime lastModified, List<TagDTO> tags) {
		this.quote = quote;
		this.created = created;
		this.lastModified = lastModified;
		this.tags = tags != null ? tags : new ArrayList<>();
	}

	public QuoteDTO(String quote) {
		this.quote = quote;
		this.created = LocalDateTime.now();
		this.lastModified = LocalDateTime.now();
		this.tags = new ArrayList<>();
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

	public List<TagDTO> getTags() {
		return tags;
	}

	public void setQuote(String quote) {
		this.quote = quote;
	}

	public void setLastModified(LocalDateTime lastModified) {
		this.lastModified = lastModified;
	}

	public void setTags(List<TagDTO> tags) {
		this.tags = tags != null ? tags : new ArrayList<>();
	}
}
