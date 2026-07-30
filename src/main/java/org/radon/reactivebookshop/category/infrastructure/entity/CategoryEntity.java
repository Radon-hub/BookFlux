package org.radon.reactivebookshop.category.infrastructure.entity;

import lombok.Getter;
import lombok.Setter;
import org.radon.reactivebookshop.common.BaseEntity;
import org.springframework.data.relational.core.mapping.Table;

@Table("categories")
@Getter
@Setter
public class CategoryEntity extends BaseEntity {

    private String name;

    private String description;

    public CategoryEntity() {}

    public CategoryEntity(String name, String description) {
        this.name = name;
        this.description = description;
    }

}
