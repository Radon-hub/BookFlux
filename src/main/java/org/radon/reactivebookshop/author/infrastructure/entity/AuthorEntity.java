package org.radon.reactivebookshop.author.infrastructure.entity;

import lombok.Getter;
import lombok.Setter;
import org.radon.reactivebookshop.common.BaseEntity;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;

@Table("authors")
@Getter
@Setter
public class AuthorEntity extends BaseEntity {
    private String name;

    private String biography;

    private LocalDate birthDate;

    public AuthorEntity() {
    }

    public AuthorEntity(String name, String biography, LocalDate birthDate) {
        this.name = name;
        this.biography = biography;
        this.birthDate = birthDate;
    }
}
