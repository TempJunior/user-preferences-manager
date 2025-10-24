package io.tempjunior.user_preference_manager.application.dtos.request;

public record UserAccountRequestDTO(
        String login,
        String password
) {
}
