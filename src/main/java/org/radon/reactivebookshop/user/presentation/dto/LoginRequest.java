package org.radon.reactivebookshop.user.presentation.dto;

public record LoginRequest(
        String email,
        String password
) {
}
