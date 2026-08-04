package org.radon.reactivebookshop.user.presentation.dto;

public record SignUpRequest(
        String email,
        String password,
        String passwordConfirmation,
        String firstName,
        String lastName
) {
}
