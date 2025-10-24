package io.tempjunior.user_preference_manager.application.dtos.response;

import io.tempjunior.user_preference_manager.domain.entities.UserAccount;

import java.time.LocalDateTime;

public record UserAccountResponseDTO(
        String login,
        LocalDateTime createdAt

) {
    public UserAccountResponseDTO(UserAccount createdUser) {
        this(createdUser.getLogin(), createdUser.getCreatedAt());
    }
}
