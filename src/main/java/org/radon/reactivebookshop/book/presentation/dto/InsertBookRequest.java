package org.radon.reactivebookshop.book.presentation.dto;

import java.math.BigDecimal;

public record InsertBookRequest(
        String title,
        String isbn,
        String description,
        BigDecimal price,
        Long authorId,
        Long categoryId
) {
}
