package org.radon.reactivebookshop.user.infrastructure.entity;

import lombok.Getter;
import lombok.Setter;
import org.radon.reactivebookshop.user.domain.Role;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;
import java.util.UUID;

@Table("users")
@Getter
@Setter
public class UserEntity {
    @Id
    private UUID id;

    private String firstName;

    private String lastName;

    private String email;

    private Role role;

    private String passwordHash;

    private Boolean enabled;

    @CreatedDate
    private Instant createdAt;

    @LastModifiedDate
    private Instant updatedAt;

    public UserEntity() {}

    public UserEntity(String firstName, String lastName, String email, Role role, String passwordHash, Boolean enabled) {
        this.id = UUID.randomUUID();
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.role = role;
        this.passwordHash = passwordHash;
        this.enabled = enabled;
    }
}
