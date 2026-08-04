package org.radon.reactivebookshop.user.presentation.dto;

public record LoginResponse(
        String access_token,
        String refresh_token
) {
}
