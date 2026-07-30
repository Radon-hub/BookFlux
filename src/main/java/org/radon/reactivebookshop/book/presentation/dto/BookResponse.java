package org.radon.reactivebookshop.book.presentation.dto;

import java.math.BigDecimal;

public record BookResponse(
        Long id,
        String title,
        String isbn,
        String description,
        BigDecimal price,
        String author,
        String category
) {
}
