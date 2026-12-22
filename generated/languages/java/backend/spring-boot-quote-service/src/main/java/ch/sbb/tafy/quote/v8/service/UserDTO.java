package ch.sbb.tafy.quote.v8.service;

import java.time.LocalDateTime;

public class UserDTO {
    private String username;
    private String password;
    private Boolean enabled;
    private ProfileDTO profile;

    // No-arg constructor for Jackson
    public UserDTO() {
    }

    public UserDTO(String username) {
        this.username = username;
    }

    public UserDTO(String username, Boolean enabled, ProfileDTO profile) {
        this.username = username;
        this.enabled = enabled;
        this.profile = profile;
    }


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public ProfileDTO getProfile() {
        return profile;
    }

    public void setProfile(ProfileDTO profile) {
        this.profile = profile;
    }

    @Override
    public String toString() {
        return "UserDTO{" +
                ", username='" + username + '\'' +
                ", enabled=" + enabled +
                '}';
    }
}

