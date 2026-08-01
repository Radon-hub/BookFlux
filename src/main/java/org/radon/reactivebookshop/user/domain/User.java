package org.radon.reactivebookshop.user.domain;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.Instant;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

public class User implements UserDetails {

    private final UUID id;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String passwordHash;
    private final Boolean enabled;
    private final Role role;
    private final Instant createdAt;
    private final Instant updatedAt;

    public User(Builder builder) {
        this.id = builder.id;
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.email = builder.email;
        this.passwordHash = builder.passwordHash;
        this.enabled = builder.enabled;
        this.createdAt = builder.createdAt;
        this.updatedAt = builder.updatedAt;
        this.role = builder.role;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(role);
    }

    @Override
    public @Nullable String getPassword() {
        return email;
    }

    @Override
    public String getUsername() {
        return passwordHash;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    public static class Builder{
        private UUID id;
        private String firstName;
        private String lastName;
        private String email;
        private String passwordHash;
        private Role role;
        private Boolean enabled;
        private Instant createdAt;
        private Instant updatedAt;

        public Builder setId(UUID id){
            this.id = id;
            return this;
        }
        public Builder setFirstName(String firstName){
            this.firstName = firstName;
            return this;
        }
        public Builder setLastName(String lastName){
            this.lastName = lastName;
            return this;
        }
        public Builder setEmail(String email){
            this.email = email;
            return this;
        }
        public Builder setRole(Role role){
            this.role = role;
            return this;
        }
        public Builder setPasswordHash(String passwordHash){
            this.passwordHash = passwordHash;
            return this;
        }
        public Builder setEnabled(Boolean enabled){
            this.enabled = enabled;
            return this;
        }
        public Builder setCreatedAt(Instant createdAt){
            this.createdAt = createdAt;
            return this;
        }
        public Builder setUpdatedAt(Instant updatedAt){
            this.updatedAt = updatedAt;
            return this;
        }
        public User build(){
            return new User(this);
        }

    }


    public Role getRole() {
        return role;
    }

    public UUID getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", passwordHash='" + passwordHash + '\'' +
                ", enabled=" + enabled +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
