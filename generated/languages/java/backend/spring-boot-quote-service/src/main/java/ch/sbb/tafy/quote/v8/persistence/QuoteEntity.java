package ch.sbb.tafy.quote.v8.persistence;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity(name = "QuoteEntityV8")
@Table(name = "quotes")
public class QuoteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String quote;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_profile_id", nullable = false)
    private ProfileEntity userProfile;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "quote_tags",
            joinColumns = @JoinColumn(name = "quote_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    private Set<TagEntity> tags = new HashSet<>();

    @UpdateTimestamp @Column
    private LocalDateTime lastModified;

    @CreationTimestamp @Column
    private LocalDateTime created;

    public QuoteEntity() {
    }

    public QuoteEntity(String quote, LocalDateTime lastModified) {
        this.quote = quote;
        this.lastModified = lastModified;
    }

    public Long getId() {
        return id;
    }

    public String getQuote() {
        return quote;
    }

    public void setQuote(String quote) {
        this.quote = quote;
    }

    public LocalDateTime getLastModified() {
        return lastModified;
    }

    public void setLastModified(LocalDateTime lastModified) {
        this.lastModified = lastModified;
    }

    public LocalDateTime getCreatedDate() {
        return created;
    }

    public ProfileEntity getUserProfile() {
        return userProfile;
    }

    public void setUserProfile(ProfileEntity userProfile) {
        this.userProfile = userProfile;
    }

    public Set<TagEntity> getTags() {
        return tags;
    }

    public void setTags(Set<TagEntity> tags) {
        this.tags = tags;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        QuoteEntity that = (QuoteEntity) o;
        return Objects.equals(id, that.id) && Objects.equals(quote, that.quote);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, quote);
    }
}
