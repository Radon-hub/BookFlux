package org.radon.reactivebookshop.author.domain;

import java.time.LocalDate;

public class Author {

    private final Long id;
    private final String name;
    private final String biography;
    private final LocalDate birthDate;

    private Author(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.biography = builder.biography;
        this.birthDate = builder.birthDate;
    }


    public static class Builder {

        private Long id;

        private String name;

        private String biography;

        private LocalDate birthDate;

        public Builder setId(Long id) {
            this.id = id;
            return this;
        }

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setBiography(String biography) {
            this.biography = biography;
            return this;
        }
        public Builder setBirthDate(LocalDate birthDate) {
            this.birthDate = birthDate;
            return this;
        }

        public Author build() {
            return new Author(this);
        }

    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBiography() {
        return biography;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    @Override
    public String toString() {
        return "Author{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", biography='" + biography + '\'' +
                ", birthDate=" + birthDate +
                '}';
    }
}
