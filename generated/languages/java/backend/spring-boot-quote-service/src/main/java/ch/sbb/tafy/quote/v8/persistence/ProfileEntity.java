package ch.sbb.tafy.quote.v8.persistence;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity(name = "ProfileEntityV8")
@Table(name = "user_profiles")
public class ProfileEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "username", nullable = false)
    private UserEntity user;

    @OneToMany(mappedBy = "userProfile", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QuoteEntity> quotes = new ArrayList<>();

    @UpdateTimestamp
    @Column
    private LocalDateTime lastModified;

    @CreationTimestamp
    @Column
    private LocalDateTime created;

    public ProfileEntity() {
    }

    public ProfileEntity(String email, UserEntity user) {
        this.email = email;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public UserEntity getUser() {
        return user;
    }

    public void setUser(UserEntity user) {
        this.user = user;
    }

    public List<QuoteEntity> getQuotes() {
        return quotes;
    }

    public void setQuotes(List<QuoteEntity> quotes) {
        this.quotes = quotes;
    }

    public void addQuote(QuoteEntity quote) {
        quotes.add(quote);
        quote.setUserProfile(this);
    }

    public void removeQuote(QuoteEntity quote) {
        quotes.remove(quote);
        quote.setUserProfile(null);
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProfileEntity that = (ProfileEntity) o;
        return Objects.equals(id, that.id) && Objects.equals(email, that.email) && Objects.equals(user, that.user);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, email, user);
    }
}

