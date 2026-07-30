package org.radon.reactivebookshop.inventory.infrastructure.entity;

import lombok.Getter;
import lombok.Setter;
import org.radon.reactivebookshop.common.BaseEntity;
import org.springframework.data.annotation.Version;
import org.springframework.data.relational.core.mapping.Table;

@Table("inventory")
@Getter
@Setter
public class InventoryEntity extends BaseEntity {

    private Long bookId;

    private Integer quantity;

    private Integer reservedQuantity;

    @Version
    private Long version;

    public InventoryEntity(){}

    public InventoryEntity(Long bookId, Integer quantity, Integer reservedQuantity) {
        this.bookId = bookId;
        this.quantity = quantity;
        this.reservedQuantity = reservedQuantity;
    }
}
